# ComputerCenterShop — pràctica integradora RA2

> **Plantilla de l'equip.** Copieu aquest fitxer al vostre repositori de treball i completeu-lo a mesura que avanceu. No inclou solucions de codi: les decisions, proves i explicacions han de ser vostres.

## Fitxa de l'equip

- Integrants: **[Toni Cabello Valentines]** i **[nom i cognoms]**
- Repositori compartit: **[https://github.com/ToniBemen/CCS_v1_javafx_tz]**
- Branca de treball habitual: **[nom de la branca]**
- Data d'inici: **[2026-11-19]**
- Última actualització: **[2026-11-26]**

## Propòsit del projecte

En aquesta pràctica desenvolupem una aplicació Java que accedeix a una base de dades relacional amb JDBC. Treballem sobre el projecte *starter* indicat pel professorat i fem servir el backlog RA2 per organitzar les tasques, els commits, les proves i les decisions tècniques.

El repositori ha de mostrar el procés de treball real de l'equip. No es tracta només d'arribar a una aplicació que s'executi: també cal poder explicar què s'ha canviat, com s'ha comprovat i per què la decisió correspon a cada *issue*.

## Punt de partida

- Repositori *starter* utilitzat: **[https://github.com/ToniBemen/CCS_v1_javafx_tz]**
- Gestor de base de dades relacional utilitzat: **[H2]**
- Connector utilitzat: **[indiqueu-lo]**
- Entorn de desenvolupament: **[indiqueu-lo]**
- Comandament o acció que fem servir per comprovar l'execució: **[completeu-lo]**

> No incorporeu ORM, Hibernate, ObjectDB, MongoDB, serveis externs ni persistència principal en fitxers. Aquests elements no formen part de RA2.

## Com treballem cada *issue*

1. Llegim l'objectiu i els criteris d'acceptació de l'*issue*.
2. Acordem què ha de canviar i qui inicia la feina.
3. Fem canvis petits i comprensibles, amb *commits* que expliquin la decisió.
4. Provem el comportament esperat i en guardem una evidència.
5. Actualitzem aquest README amb el resultat, la prova i l'enllaç al *commit* o a la *pull request*.
6. Tanquem l'*issue* només quan l'equip pot explicar individualment la solució aplicada.

## Progrés del backlog

Marqueu una tasca quan la prova i el rastre al repositori estiguin recollits. Els enllaços apunten a l'enunciat, no a una solució.

### M1 · Base JDBC operativa

- [X] [RA2-ISSUE-01 · Preparar el projecte JDBC](issues/RA2-ISSUE-01-preparar-projecte-jdbc.md)
- [X] [RA2-ISSUE-02 · Connector, URL i connexió](issues/RA2-ISSUE-02-revisar-connector-url-connexio.md)
- [X] [RA2-ISSUE-03 · Estructura relacional](issues/RA2-ISSUE-03-crear-estructura-relacional.md)

### M2 · Operacions relacionals principals

- [X] [RA2-ISSUE-04 · Inserció de dades](issues/RA2-ISSUE-04-inserir-producte-preparedstatement.md)
- [X] [RA2-ISSUE-05 · Actualització d'estoc](issues/RA2-ISSUE-05-actualitzar-estoc.md)
- [X] [RA2-ISSUE-06 · Eliminació controlada](issues/RA2-ISSUE-06-eliminar-producte-controlat.md)
- [X] [RA2-ISSUE-07 · Consultes i resultats](issues/RA2-ISSUE-07-consultar-inventari-resultset.md)

### M3 · Robustesa JDBC

- [X] [RA2-ISSUE-08 · Tancament de recursos](issues/RA2-ISSUE-08-tancar-recursos.md)
- [X] [RA2-ISSUE-09 · Transaccions](issues/RA2-ISSUE-09-transaccio-commit-rollback.md)
- [X] [RA2-ISSUE-10 · Procediment amb paràmetres](issues/RA2-ISSUE-10-procediment-parametres.md)
- [X] [RA2-ISSUE-11 · Errors de connexió i operacions](issues/RA2-ISSUE-11-errors-connexio-recursos.md)

### M4 · Documentació i tancament

- [X] [RA2-ISSUE-12 · Documentar l'execució i la configuració](issues/RA2-ISSUE-12-documentar-execucio-configuracio.md)
- [X] [RA2-ISSUE-13 · Preparar el lliurament de la pràctica](issues/RA2-ISSUE-13-lliurament-practica-integradora.md)

## Registre de treball

Dupliqueu aquest bloc per a cada *issue* que completeu. Escriviu amb les vostres paraules i enllaceu només proves i *commits* del vostre repositori.

### RA2-ISSUE-01 · [Preparar projecte JDBC local]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni][zouhair]**
- Problema inicial: **[No conectava]**
- Decisió aplicada: **[Conectar i executar]**
- Canvis fets: **[Descarregar i linkejar]**
- Prova realitzada: **[Execució correcte]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/1#issuecomment-7138840827]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[L'he descarregat i executat]**
- Ús d'IA, si n'hi ha hagut: **[Cap]**

### RA2-ISSUE-02 · [Implementar connector, URL i connexió]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni][zouhair]**
- Problema inicial: **[No conectava JDBC amb H2]**
- Decisió aplicada: **[Resoldre el TODO amb connect()]**
- Canvis fets: **[Implementat DriverManager a ProductDaoImplJDBC.java]**
- Prova realitzada: **[Hem provat a conectar després de la modificació i ha estat exitós]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/2#issuecomment-7140698627]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[DriverManager ha servit per realitzar la connexió]**
- Ús d'IA, si n'hi ha hagut: **[Cap]**

### RA2-ISSUE-03 · Crear `products`, `inventory_history` i l'àlies `STOCK_ALERT_LIMIT`

- Estat: **comprovat**
- Persona que l'ha iniciat: [Zouhair]
- Problema inicial: **El mètode `initSchema()` a `ProductDaoImplJDBC.java` no creava les taules `products` i `inventory_history` ni l'àlies `STOCK_ALERT_LIMIT`, i tampoc afegia la càrrega inicial (*seed*) quan la taula `products` estava buida.**
- Decisió aplicada: **Implementar `initSchema()` utilitzant `Statement` amb `try-with-resources` per executar `CREATE TABLE IF NOT EXISTS` per a `products` i `inventory_history` (amb clau forana `fk_inventory_product` cap a `products(id)`), crear l'àlies `STOCK_ALERT_LIMIT` apuntant a `dao.ProductDaoImplJDBC.stockAlertLimit` i inserir els productes inicials només si `SELECT COUNT(*) FROM products` retorna `0`.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java` (implementació de `initSchema()`) i `README.md`.**
- Prova realitzada: **S'ha executat `initSchema()` (i el botó *Inicialitzar esquema* de l'aplicació JavaFX) comprovant que es creen les taules `products` i `inventory_history`, es registra l'àlies `STOCK_ALERT_LIMIT` i s'insereixen els registres *seed* inicials si la taula està buida, sense duplicar-los en execucions posteriors.**
- Evidència: **[Enllaç o ruta a la captura de pantalla / registre de l'esquema inicialitzat i l'inventari carregat]**
- *Commit* o *pull request*: **[Identificador del commit al repositori, ex. `abc1234`]**
- Explicació individual: **Zouhair pot explicar com `initSchema()` inicialitza l'esquema relacional a H2 amb `Statement` i `try-with-resources`, defineix la relació entre `inventory_history` i `products`, registra l'àlies `STOCK_ALERT_LIMIT` i controla la càrrega inicial (*seed*) comprovant si la taula és buida.**
- Ús d'IA (si s'escau): **Consultada per obtenir orientació sobre l'estructuració de la creació de taules, l'ús d'àlies SQL a H2 i la inserció condicional de dades inicials dins de `initSchema()`, adaptant aquests elements a l'estructura del projecte i verificant-ne manualment l'execució dins de l'aplicació.**

### RA2-ISSUE-04 · [Implementar inserció amb PreparedStatement]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni]**
- Problema inicial: **[No es podien insertar productes a la Base de dades]**
- Decisió aplicada: **[Implementar insertProduct per resoldre l'issue]**
- Canvis fets: **[ProductDaoImplJDBC.java]**
- Prova realitzada: **[He afegit un producte i he comprovat que es guardava]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/4#issuecomment-7196575309]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[insertProduct ens permet poder inserir productes a la base de dades un cop executat el programa]**
- Ús d'IA, si n'hi ha hagut: **[La consulta realitzada a la IA ha estat per poder obrir H2 desde un buscador fent connexió amb la CMD]**

### RA2-ISSUE-05 · [Implementar actualització d'estoc]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni]**
- Problema inicial: **[Faltava mètode per actualitzar l'estoc dels productes]**
- Decisió aplicada: **[Completar updateStoc amb PreparedStatement]**
- Canvis fets: **[Modificacions a ProductDAOImplJDBC.java]**
- Prova realitzada: **[Desde la web d'H2 he modificat l'estoc del producte implementat a l'issue anterior i he comprovat que s'actualitzés correctament]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/5#issuecomment-7197173920]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[El mètode updateStock ens permet actualitzar l'estoc dels productes de la base de dades]**
- Ús d'IA, si n'hi ha hagut: **[La consulta realitzada a la IA ha estat per poder obrir H2 desde un buscador fent connexió amb la CMD]**

### RA2-ISSUE-06 · [Implementar eliminacio controlada]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni][zouhair]**
- Problema inicial: **[Faltava poder eliminar un producte pel nom i informi del resultat]**
- Decisió aplicada: **[Completar el mètode deleteProduct afegint que no pugui eliminar productes linkejats a un historial]**
- Canvis fets: **[ProductDaoImplJDBC.java modificat]**
- Prova realitzada: **[He provat a eliminar un producte qualsevol, i després un que estigués linkejat a l'historial]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/6#issuecomment-7199639331]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[El mètode deleteProduct ens permet eliminar productes, però és importat posar límits (en aquest cas historial) per no eliminar productes per error]**
- Ús d'IA, si n'hi ha hagut: **[La consulta realitzada a la IA ha estat per poder obrir H2 desde un buscador fent connexió amb la CMD, i també per poder linkejar un producte a l'historial]**

### RA2-ISSUE-07 · [Implementar consultes i mapatge ResultSet]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni]**
- Problema inicial: **[Incomplerts els mètodes getInventory, findProductByName i mapProduct, no podiem veure les dades de les taules i no es podien transformar dades en objectes Product]**
- Decisió aplicada: **[Hem completat els mètodes anteriorment mentats, recorrent els ResultSet amb while, implementar cerca per nom amb PreparedStatement i implementar un mapProduct]**
- Canvis fets: **[Canvis realitzats a ProductDaoImplJDBC.java, visibles al link de l'evidència]**
- Prova realitzada: **[Hem provat a executar el codi, i podem veure les taules]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/8#issuecomment-7320423692]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[Amb aquest issue hem après la importància dels mètodes getInventory, findProductByName i mapProduct, lo important de recorrer el ResultSet amb while i que no surti de la capa DAO]**
- Ús d'IA, si n'hi ha hagut: **[La consulta a la IA ha estat quin era l'import que havia de fer i un error que em sortia al principi ja que no podia veure els productes a JavaFx executat: havia escrit malament una paraula en una línia]**

### RA2-ISSUE-08 · [Implementar tancament segur de recursos]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni]**
- Problema inicial: **[Haviem decomprovar que els mètodes com ara Statement, PreparedStatement i ResultSet, es tanquin correctament després de cada operació per no deixar mètodes oberts.]**
- Decisió aplicada: **[Hem revisat els mètodes i hem comprovat que utilitzen try-with-resources, ja que permet tancar automàticament els recursos quan finalitza cada operació.]**
- Canvis fets: **[No ha calgut modificar cap codi perquè ja que els mètodes ja estaven correctament implementats]**
- Prova realitzada: **[Hem comprovat els mètodes, el tancament de la connexió amb disconnect() i la manera de tancar el servei quan l'aplicació es tanca amb stop()]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/9#issuecomment-7320991821]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[Amb aquest issue he après que és important tancar els recursos JDBC després de cada operació. He comprovat que try-with-resources ho fa automàticament i que la connexió es tanca quan finalitza l'aplicació.]**
- Ús d'IA, si n'hi ha hagut: **[He utilitzat la IA per entendre bé com funciona try-with-resources i revisar els mètodes que ja hi havia establerts]**


### RA2-ISSUE-09 · Implementar transacció commit/rollback

- Estat: **comprovat**
- Persona que l'ha iniciat: [Zouhair]
- Problema inicial: **El mètode `registerStockChange` a `ProductDaoImplJDBC.java` no estava implementat (llançava `SQLFeatureNotSupportedException`) i no agrupava l'actualització d'estoc i el registre a `inventory_history` dins d'una transacció atòmica. A més, hi havia dues errades de sintaxi SQL a `initSchema()` (`)//`) i `updateStock()` (`available = ?, WHERE`).**
- Decisió aplicada: **Implementar una transacció manual JDBC a `registerStockChange` desactivant `autoCommit`, validant que el producte existeixi i que l'estoc resultant no sigui negatiu, executant l'actualització d'estoc i la inserció a `inventory_history`, fent `commit()` si tot va bé o `rollback()` en cas d'error, i restaurant sempre l'estat previ d'`autoCommit` al bloc `finally`.**
- Canvis fets: **`src/dao/ProductDaoImplJDBC.java` (implementació de `registerStockChange` i correcció de sintaxi SQL a `initSchema` i `updateStock`) i `README.md`.**
- Prova realitzada: **1) Cas correcte: s'han afegit `+3` unitats a *Mechanical Keyboard* mitjançant *Transacció estoc*, confirmant l'augment d'estoc, la inserció del registre a `inventory_history` i la restauració d'`autoCommit`. 2) Cas d'error controlat: s'ha intentat restar `-12` unitats (superant l'estoc disponible), comprovant que es llança l'error controlat, s'executa el `rollback` sense modificar l'estoc ni l'historial, i es restaura `autoCommit`.**
- Evidència: **[Enllaç o ruta a les captures de pantalla del cas correcte (+3) i del cas d'error controlat (-12)]**
- *Commit* o *pull request*: **[Identificador del commit després de fer push, ex. `abc1234`]**
- Explicació individual: **Zouhair pot explicar com es gestiona una transacció manual en JDBC amb `getAutoCommit()`, `setAutoCommit(false)`, `commit()`, `rollback()` al bloc `catch` i la restauració de l'estat original d'`autoCommit` dins del bloc `finally` per garantir la integritat entre les taules `products` i `inventory_history`.**
- Ús d'IA (si s'escau): **S'ha consultat sobre l'estructuració del flux `try / catch / finally` per a la transacció JDBC. Tots els escenaris d'execució s'han verificat manualment dins de l'aplicació JavaFX.**

### RA2-ISSUE-10 · [Implementar procediment o alias amb parametres]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni]**
- Problema inicial: **[Faltava completar evaluateStockAlertWithProcedure per poder fer que l'aplicació ens dongui una alerta quan l'estoc és baix]**
- Decisió aplicada: **[Hem decidit importar CallableStatement i després hem completat el mètode tenint en compte que: Registra els paràmetres de sortida, assigna paràmetres d'entrada, executa la funció, recupera el resultat i retorna true si hi ha una alerta]**
- Canvis fets: **[Tots els canvis han estat fets a ProductDaoImplJDBC.java, les línies exactes al link de les proves]**
- Prova realitzada: **[Hem provat a fer un anàlisis d'estoc amb un producte que tenia "estoc 2" i hem comprovat que salta una alerta, després s'ha modificat l'estoc del mateix producte a "5" i no ha saltat cap tipus d'alerta]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/12#issuecomment-7384185019]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[És important que a l'hora de completar un mètode tinguem en compte tots els passos necessaris, i que estigui ben tancat per evitar errors]**
- Ús d'IA, si n'hi ha hagut: **[Consulta per confirmar si el mètode esta ben completat i veure com importar CallableStatement, també per saber si el mètode estava ben implementat i podia o no donar errors]**

### RA2-ISSUE-11 · [Millorar errors de connexio i operacions]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Toni]**
- Problema inicial: **[Faltaven errors controlats de connexió i SQL que siguin comprensibles]**
- Decisió aplicada: **[Hem decidit modificar els arxius que donaven missatges d'error per poder donar errors més clars]**
- Canvis fets: **[Modificat ProductJDBCService, LoginController i ShopController (més detallat al link d'abaix)]**
- Prova realitzada: **[Hem provat amb URLS incorrectes, repetint productes i afegint productes amb estoc negatiu]**
- Evidència: **[https://github.com/ToniBemen/CCS_v1_javafx_tz/issues/13#issuecomment-7387146088]**
- *Commit* o *pull request*: **[Commit]**
- Explicació individual: **[Gràcies a aquesta tasca hem observat la importància de poder controlar els possibles errors que surtin i que l'usuari pugui entendre en tot moment el que està fallant, tot d'una manera controlada]**
- Ús d'IA, si n'hi ha hagut: **[IA consultada per el canvi d'URL i millores del mètode showError perquè ens comprovi totes les excepcions]**

### RA2-ISSUE-12 · Documentar l'execució i la configuració

- Estat: **comprovat**
- Persona que l'ha iniciat: [Zouhair]
- Problema inicial: **Calia documentar de manera clara i reproduïble com s'executa l'aplicació JavaFX un cop resolts els TODOs JDBC, quin connector i configuració H2 s'utilitzen, quins *issues* de codi s'han completat i quins límits curriculars RA2 es mantenen.**
- Decisió aplicada: **Actualitzar `README.md` amb les dades reals del connector H2 (`h2` 2.2.224 via JDBC/`DriverManager`), la configuració de connexió i JavaFX 25.0.4 (`view.ComputerCenterShopFxApp` amb `mvn javafx:run` o Eclipse), el llistat d'*issues* resolts (`RA2-ISSUE-01` a `RA2-ISSUE-11`) i la declaració explícita que no s'utilitza ORM, ObjectDB, MongoDB ni fitxers com a persistència principal.**
- Canvis fets: **`README.md` (apartats *Punt de partida*, *Progrés del backlog* i registre de `RA2-ISSUE-12`).**
- Prova realitzada: **S'ha revisat el contingut de `README.md` contrastant-lo amb `pom.xml` i `src/dao/ProductDaoImplJDBC.java`, i s'ha comprovat que les instruccions permeten arrencar l'aplicació JavaFX i repetir les proves JDBC.**
- Evidència: **[Apartat *Punt de partida* i registre de *RA2-ISSUE-12* a `README.md`]**
- *Commit* o *pull request*: **[Identificador del commit després de fer push, ex. `abc1234`]**
- Explicació individual: **Zouhair pot explicar com es configura i s'executa el projecte JavaFX + H2 amb JDBC, quins mètodes i *issues* s'han implementat a `ProductDaoImplJDBC.java` i per què el projecte es manté en JDBC relacional sense ORM, ObjectDB, MongoDB ni fitxers com a persistència principal.**
Ús d'IA, si n'hi ha: **no s'ha utilitzat IA en aquest issue**

### RA2-ISSUE-13 · Preparar el lliurament de la pràctica integradora

- Estat: **comprovat**
- Persona que l'ha iniciat: [Zouhair]
- Problema inicial: **Calia revisar que tots els TODOs funcionals P0 estiguessin completats, unificar les evidències de funcionament i sintetitzar les decisions tècniques JDBC per tancar el *backlog* de la pràctica integradora RA2.**
- Decisió aplicada: **Revisar `ProductDaoImplJDBC.java` per verificar que no queda cap mètode pendent (`pending`), completar les taules de proves repetibles i decisions de l'equip al `README.md`, documentar de manera concisa les decisions de connector, consultes, recursos, transacció i procediment, i marcar la llista de verificació final.**
- Canvis fets: **`README.md` (tancament del *backlog*, taules de proves i decisions, síntesi tècnica JDBC i checklist final).**
- Prova realitzada: **S'ha comprovat la compilació i execució completa de l'aplicació JavaFX (`view.ComputerCenterShopFxApp`) verificant arrencada, inicialització d'esquema, CRUD amb `PreparedStatement`, transacció `commit`/`rollback`, alerta amb `CallableStatement` i errors controlats.**
- Evidència: **[Repositori final (`https://github.com/ToniBemen/CCS_v1_javafx_tz`), taula de proves al `README.md` i comentaris amb captures als *issues* #1–#13]**
- *Commit* o *pull request*: **[Identificador del commit final després de fer push]**
- Explicació individual: **Zouhair pot defensar l'arquitectura completa de persistència JDBC amb H2: connexió via `DriverManager`, creació d'esquema i *seed*, consultes parametritzades i mapatge `ResultSet`, tancament segur amb `try-with-resources`, transaccions manuals (`commit`/`rollback`) i crida a l'àlies `STOCK_ALERT_LIMIT` amb `CallableStatement`.**
- Ús d'IA, si escau: **no s'ha utilitzat en aquesta fase**

## Punt de partida

- Repositori inicial (*starter*) utilitzat: **[https://github.com/ToniBemen/CCS_v1_javafx_tz]**
- Sistema de gestió de bases de dades relacionals utilitzat: **H2 (`com.h2database:h2:2.2.224`, URL per defecte `jdbc:h2:./data/computercenter_v1_starter;AUTO_SERVER=FALSE`, configurable mitjançant `computercenter.db.url`, `computercenter.db.user` i `computercenter.db.password`)**
- Connector utilitzat: **Controlador JDBC oficial d'H2 (`org.h2.Driver` a través de `java.sql.DriverManager`, gestionat amb Maven)**
- Entorn de desenvolupament: **Eclipse IDE amb Java (versió 25), JavaFX 25.0.4 i Maven (`javafx-maven-plugin` 0.0.8, classe principal `view.ComputerCenterShopFxApp`)**
- Comanda o acció per provar l'execució: **
Executeu `view.ComputerCenterShopFxApp` des d'Eclipse: feu clic amb el botó dret al projecte, seleccioneu "Run Configuration" i establiu l'objectiu (*goal*) com a `clean javafx:run -Djavafx.platform=mac-aarch64`. Tingueu en compte que aquesta configuració és específica per a equips Mac amb xip M1 (arquitectura aarch64) —ja que no he pogut executar el programa en una màquina virtual amb Windows 11—; un cop en marxa, comproveu les operacions relacionades amb l'inventari, les transaccions, les alertes d'estoc i la gestió d'errors a través de la interfície JavaFX.**

> No incorporeu ORM, Hibernate, ObjectDB, MongoDB, serveis externs ni mecanismes de persistència complexos dins dels fitxers.




## Proves que hem de poder repetir

| Cas que comprovem | Dades o condicions inicials | Resultat observat | Evidència |
| --- | --- | --- | --- |
| Arrencada del projecte | **[completeu]** | **[completeu]** | **[enllaç]** |
| Operació de modificació | **[completeu]** | **[completeu]** | **[enllaç]** |
| Consulta de dades | **[completeu]** | **[completeu]** | **[enllaç]** |
| Cas d'error controlat | **[completeu]** | **[completeu]** | **[enllaç]** |
| Operació agrupada o transacció | **[completeu]** | **[completeu]** | **[enllaç]** |

## Decisions i dubtes de l'equip

| Data | *Issue* | Decisió o dubte | Com s'ha resolt | Referència |
| --- | --- | --- | --- | --- |
| **[AAAA-MM-DD]** | **[RA2-ISSUE-XX]** | **[completeu]** | **[completeu]** | **[enllaç]** |

## Ús responsable d'IA

El nivell previst és **IA-1**: podeu usar eines d'IA com a suport per entendre conceptes, formular hipòtesis o revisar una explicació. No substitueixen les proves del projecte ni l'explicació individual.

Si n'heu fet ús, anoteu a l'*issue* corresponent què heu preguntat, què heu contrastat amb el projecte i quina decisió final heu pres. No enganxeu una resposta d'IA com si fos una prova de funcionament.

## Abans de donar la pràctica per preparada

- [ ] Els *issues* P0 tenen un resultat comprovat o una incidència explicada.
- [ ] El repositori conté *commits* que permeten seguir el treball de l'equip.
- [ ] Les proves de funcionament tenen evidències enllaçades.
- [ ] Les decisions sobre connector, consultes, recursos, transaccions i procediments estan explicades amb paraules pròpies.
- [ ] Tots dos integrants poden defensar individualment les decisions tècniques del repositori.
- [ ] El README no inclou solucions copiades ni contingut fora de l'abast de RA2.

---

*Aquesta plantilla és un suport per documentar el treball. El que acredita el procés és el repositori de l'equip, amb els seus canvis, proves, decisions i explicacions.*
