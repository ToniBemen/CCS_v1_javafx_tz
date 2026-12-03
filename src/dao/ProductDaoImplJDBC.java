package dao;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.PreparedStatement;
import model.Product;
import model.Amount;
import java.sql.CallableStatement;

public class ProductDaoImplJDBC implements ProductDao {
	private static final String DEFAULT_DB_URL = "jdbc:h2:./data/computercenter_v1_starter;AUTO_SERVER=FALSE";
	private static final String DEFAULT_USER = "sa";
	private static final String DEFAULT_PASSWORD = "";

	private Connection conn;

	@Override
	public void connect() throws SQLException {
		String url = System.getProperty("computercenter.db.url", DEFAULT_DB_URL);
		String user = System.getProperty("computercenter.db.user", DEFAULT_USER);
		String password = System.getProperty("computercenter.db.password", DEFAULT_PASSWORD);

		conn = DriverManager.getConnection(url, user, password);
		
	}

	@Override
	public void disconnect() throws SQLException {
		if (conn != null && !conn.isClosed()) {
			conn.close();
		}
	}


	// TODO RA2-ISSUE-03: crear products, inventory_history i l'alias STOCK_ALERT_LIMIT.
			// Pista: resol-ho amb Statement i try-with-resources, i afegeix seed inicial si la taula es buida.
	@Override
	public void initSchema() throws SQLException {
		Connection connection = requireConnection();

		String createProductsSql = """
				CREATE TABLE IF NOT EXISTS products (
					id INT AUTO_INCREMENT PRIMARY KEY,
					name VARCHAR(120) NOT NULL UNIQUE,
					wholesaler_price DECIMAL(10, 2) NOT NULL,
					available BOOLEAN NOT NULL DEFAULT TRUE,
					stock INT NOT NULL DEFAULT 0
				)
				""";

		String createInventoryHistorySql = """
				CREATE TABLE IF NOT EXISTS inventory_history (
					id INT AUTO_INCREMENT PRIMARY KEY,
					product_id INT NOT NULL,
					change_amount INT NOT NULL,
					reason VARCHAR(255),
					created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
					CONSTRAINT fk_inventory_product FOREIGN KEY (product_id) REFERENCES products(id)
				)
				""";

		String createStockAlertAliasSql = """
				CREATE ALIAS IF NOT EXISTS STOCK_ALERT_LIMIT FOR "dao.ProductDaoImplJDBC.stockAlertLimit"
				""";

		try (Statement stmt = connection.createStatement()) {
			stmt.execute(createProductsSql);
			stmt.execute(createInventoryHistorySql);
			stmt.execute(createStockAlertAliasSql);

			try (ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM products")) {
				if (rs.next() && rs.getInt(1) == 0) {
					stmt.executeUpdate("""
							INSERT INTO products (name, wholesaler_price, available, stock) VALUES
								('Laptop Ryzen 5', 520.00, TRUE, 10),
								('Mechanical Keyboard', 45.00, TRUE, 3),
								('USB-C Hub 7-in-1', 22.50, TRUE, 15)
							""");
				}
			}
		}
	}

	@Override
	public ArrayList<Product> getInventory() throws SQLException {
		ArrayList<Product> products = new ArrayList<>();
		
		String sql = "SELECT * FROM products ORDER BY name";
		
		try (Statement stmt = requireConnection().createStatement();
				ResultSet rs = stmt.executeQuery(sql)) {
			
			while (rs.next()) {
				products.add(mapProduct(rs));
			}
		}
		
		return products;
	}

	@Override
	public Product findProductByName(String name) throws SQLException {
	    String sql = "SELECT * FROM products WHERE name = ?";

	    try (PreparedStatement pstmt = requireConnection().prepareStatement(sql)) {
	        pstmt.setString(1, name);

	        try (ResultSet rs = pstmt.executeQuery()) {
	            if (rs.next()) {
	                return mapProduct(rs);
	            }
	        }
	    }

	    return null;
	}

	@Override
	public int insertProduct(Product product) throws SQLException {
		String sql = "INSERT INTO products (name, wholesaler_price, available, stock) VALUES (?, ?, ?, ?)";
		
		try (PreparedStatement pstmt = requireConnection().prepareStatement(sql)) {
			pstmt.setString(1,  product.getName());
			pstmt.setDouble(2,  product.getWholesalerPrice().getValue());
			pstmt.setBoolean(3,  product.isAvailable());
			pstmt.setInt(4,  product.getStock());
			
			return pstmt.executeUpdate();
		}
	}

	@Override
	public int updateStock(String name, int newStock) throws SQLException {
		String sql = "UPDATE products SET stock = ?, available = ? WHERE name = ?";
		
		try (PreparedStatement pstmt = requireConnection().prepareStatement(sql)) {
			pstmt.setInt(1, newStock);
			pstmt.setBoolean(2, newStock > 0);
			pstmt.setString(3,  name);
			
			return pstmt.executeUpdate();
		}
	}


	@Override
	public int deleteProduct(String name) throws SQLException {
		String sql = "DELETE FROM products WHERE name = ?";

		try (PreparedStatement pstmt = requireConnection().prepareStatement(sql)) {
        pstmt.setString(1, name);

        	try {
        		return pstmt.executeUpdate();
        	} catch (SQLException e) {
        		if (e.getErrorCode() == 23503) {
        			throw new SQLException("No es pot eliminar el producte '" + name + "' perquè té historial associat.", e);
        		}
            throw e;
        	}
		}
	}


	@Override
	public void registerStockChange(String name, int unitsToAdd) throws SQLException {
		Connection connection = requireConnection();
		boolean previousAutoCommit = connection.getAutoCommit();

		try {
			connection.setAutoCommit(false);

			Product product = findProductByName(name);
			if (product == null) {
				throw new SQLException("Producte no trobat: " + name);
			}

			int newStock = product.getStock() + unitsToAdd;
			if (newStock < 0) {
				throw new SQLException("Estoc insuficient per a '" + name + "' (estoc actual: " + product.getStock() + ").");
			}

			int updated = updateStock(name, newStock);
			if (updated == 0) {
				throw new SQLException("No s'ha pogut actualitzar l'estoc de '" + name + "'.");
			}

			String insertHistorySql = "INSERT INTO inventory_history (product_id, change_amount, reason) VALUES (?, ?, ?)";
			try (PreparedStatement pstmt = connection.prepareStatement(insertHistorySql)) {
				pstmt.setInt(1, product.getId());
				pstmt.setInt(2, unitsToAdd);
				pstmt.setString(3, unitsToAdd >= 0 ? "Alta/Reposicio d'estoc" : "Baixa/Venda d'estoc");
				pstmt.executeUpdate();
			}

			connection.commit();
		} catch (SQLException | RuntimeException e) {
			try {
				connection.rollback();
			} catch (SQLException rollbackEx) {
				e.addSuppressed(rollbackEx);
			}
			throw e;
		} finally {
			connection.setAutoCommit(previousAutoCommit);
		}
	}

	
	@Override
	public boolean evaluateStockAlertWithProcedure(int stock) throws SQLException {
		
		String sql = "{ ? = call STOCK_ALERT_LIMIT(?) }";
		
		try (CallableStatement stmt = requireConnection().prepareCall(sql)){
			
			stmt.registerOutParameter(1, java.sql.Types.INTEGER);
			stmt.setInt(2, stock);
			stmt.execute();
			
			int result = stmt.getInt(1);
			
			return result == 1;
		}
	}

	public static int stockAlertLimit(int stock) {
		return stock < 5 ? 1 : 0;
	}

	private Product mapProduct(ResultSet resultSet) throws SQLException {
		Product product = new Product(
				resultSet.getString("name"),
				new Amount(resultSet.getDouble("wholesaler_price")),
				resultSet.getBoolean("available"),
				resultSet.getInt("stock")
				);
		
		product.setId(resultSet.getInt("id"));
		
		return product;
	}

	private SQLFeatureNotSupportedException pending(String message) {
		return new SQLFeatureNotSupportedException(message);
	}

	@SuppressWarnings("unused")
	private Connection requireConnection() throws SQLException {
		if (conn == null || conn.isClosed()) {
			throw new SQLException("Connexio no disponible. Revisa RA2-ISSUE-02.");
		}
		return conn;
	}
}
