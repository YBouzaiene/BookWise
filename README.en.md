# BookWise

Multi-module Maven project (Java 17) demonstrating three tiers of Java EE
concepts: AOP with AspectJ, plain JDBC (2-tier), and Hibernate (XML + annotations).

- GroupId / ArtifactId / Version: `com.bookwise` / `bookwise` / `1.0.0`
- Packaging: `pom` (aggregator)
- Modules: `atelier1-2-aop`, `atelier3-jdbc`, `atelier4-hibernate-xml`,
  `atelier4-hibernate-annotations`

> French original: [README.md](README.md)

## Requirements

- JDK 17
- Maven 3.8+
- MySQL 8 (for atelier3 / atelier4 only)
- Apply the schema first: `sql/bookwise-init.sql`
  (creates databases `demo` with `employee`, and `bookwise` with `customer`)

## Build from the root

```powershell
cd C:\Users\yassi\bookwise
mvn -q compile
```

## Modules

### atelier1-2-aop — AspectJ (AOP)

Aspect-Oriented Programming: classic `.aj` aspect syntax **and** the
`@Aspect` annotation style, covering `call`/`execution` pointcuts,
`around`/`proceed`, and `target`/`args`.

- `metier/` — domain classes: `CustomerAccount`, `SlotCounter`, `BookingToken`
- `aspects/` — classic aspects (`log.aj`, `Log2.aj`, `log3.aj`,
  `PatchAspect.aj`, `PatchAspect2.aj`, `CounterPatchAspect.aj`,
  `TokenLimitAspect.aj`) and annotation aspects (`log1Aspect`,
  `log2Aspect`, `log3Aspect`, `CounterLog1Aspect`, `CounterLog2Aspect`)
- `application/` — entry points: `TestAccount`, `TestCounter`, `TestToken`

Weaving is done at build time with `dev.aspectj:aspectj-maven-plugin` 1.14.

### atelier3-jdbc — JDBC, 2-tier architecture

Data-centered 2-tier app: this code is the client tier, MySQL is the server tier.

- `jdbcDemo/Driver` — main entry point (console CRUD demo)
- `jdbcDemo/DBConnection` — single JDBC configuration point, overridable via env
  vars `BOOKWISE_DB_URL`, `BOOKWISE_DB_USER`, `BOOKWISE_DB_PASSWORD`
- `Logique/` — logic layer: `Employee` (POJO), `EmployeeDAO` (CRUD on `demo.employee`)
- `Graphique/Acceuil` — main entry point, Swing UI to list/search employees

```powershell
$env:BOOKWISE_DB_URL="jdbc:mysql://localhost:3306/demo?allowPublicKeyRetrieval=true&useSSL=false"
$env:BOOKWISE_DB_USER="youruser"
$env:BOOKWISE_DB_PASSWORD="yourpassword"
mvn -q org.codehaus.mojo:exec-maven-plugin:3.1.0:java "-Dexec.mainClass=jdbcDemo.Driver" -pl atelier3-jdbc
```

Swing UI: `"-Dexec.mainClass=Graphique.Acceuil"`.

### atelier4-hibernate-xml — Hibernate, XML mapping

Hibernate 5.4 with `Customer.hbm.xml` mapping on `bookwise.customer`.

- `domaine/Customer` — plain POJO (manual getters/setters)
- `dao/CustomerDAO` — CRUD via `Session`/`Transaction`
- `dao/CustomerDAOTest` — main entry point
- `resources/hibernate.cfg.xml` + `resources/domaine/Customer.hbm.xml`

### atelier4-hibernate-annotations — Hibernate, annotations + Lombok

Same DAO/test as above, but mapping via JPA annotations (`@Entity`, `@Id`,
`@Column`) and boilerplate removed with Lombok (`@Getter`, `@Setter`,
`@NoArgsConstructor`).

- `domaine/Customer` — annotated entity using Lombok
- `dao/CustomerDAO`, `dao/CustomerDAOTest`

## Database configuration

- **atelier3**: env vars (see above); defaults are `root` with empty password.
- **atelier4**: edit `atelier4-hibernate-*/src/main/resources/hibernate.cfg.xml`
  (the URLs point to `jdbc:mysql://localhost:3306/bookwise`).

A running MySQL server and the schema from `sql/` are required at runtime;
compilation does not need a database.
