# BookWise

Multi-module Maven project (Java 17) covering the course workshops: AspectJ,
plain JDBC (2-tier), Hibernate, JavaBeans, a Spring Boot micro-service and
Docker.

- GroupId / ArtifactId / Version: `com.bookwise` / `bookwise` / `1.0.0`
- Packaging: `pom` (aggregator)
- Modules: `atelier1-2-aop`, `atelier3-jdbc`, `atelier4-hibernate-xml`,
  `atelier4-hibernate-annotations`, `atelier5-hibernate-associations`,
  `atelier6-hibernate-inheritance`, `atelier7-java-beans`,
  `atelier8-microservices`
> 📄 **Project Presentation & Summary:** [project_java.pdf](project_java.pdf)
> French original: [README.md](README.md)

## Workshop overview

| Workshop | Module                              | Content                                                                           |
| -------- | ----------------------------------- | --------------------------------------------------------------------------------- |
| 1-2      | `atelier1-2-aop`                    | AspectJ: classic `.aj` + annotations, call/execution, around/proceed, target/args |
| 3        | `atelier3-jdbc`                     | 2-tier data-centered architecture: JDBC + MySQL + Swing                           |
| 4        | `atelier4-hibernate-xml`            | Hibernate: XML mapping                                                            |
| 4        | `atelier4-hibernate-annotations`    | Hibernate: annotations + Lombok                                                   |
| 5        | `atelier5-hibernate-associations`   | OneToMany / ManyToOne: XML mapping and annotations                                |
| 6        | `atelier6-hibernate-inheritance`    | Three Hibernate inheritance strategies                                            |
| 7        | `atelier7-java-beans`               | JavaBeans: simple, indexed, bound and constrained properties                      |
| 8        | `atelier8-microservices`            | Spring Boot `compte-service` (REST + H2 + Swagger)                                |
| 9        | (dockerization of `compte-service`) | Dockerfile, image, containers, Docker Compose                                     |

> The Hibernate 5 modules (4, 5, 6) and the Spring Boot 3 module (8) are
> deliberately independent: each manages its own dependency versions to avoid
> any conflict between Hibernate 5 and Hibernate 6.

## Requirements

- JDK 17
- Maven 3.8+
- MySQL 8 (for ateliers 3 to 6)
- Docker Desktop (for atelier 9)
- Apply the schemas first: `sql/bookwise-init.sql` (ateliers 3 and 4),
  `sql/atelier5-onetomany.sql` (atelier 5), `sql/atelier6-inheritance.sql` (atelier 6)

## Build from the root

```powershell
cd C:\Users\yassi\bookwise
mvn clean install
```

## Modules

### atelier1-2-aop — AspectJ (AOP)

Aspect-Oriented Programming: classic `.aj` aspect syntax **and** the
`@Aspect` annotation style, covering `call`/`execution` pointcuts,
`around`/`proceed`, and `target`/`args`.

- `metier/` — domain classes: `CustomerAccount`, `SlotCounter`, `BookingToken`
- `aspects/` — classic and annotation aspects
- `application/` — entry points: `TestAccount`, `TestCounter`, `TestToken`

Weaving is done at build time with `dev.aspectj:aspectj-maven-plugin` 1.14.

### atelier3-jdbc — JDBC, 2-tier architecture

- `jdbcDemo/Driver` — main entry point (console CRUD demo)
- `jdbcDemo/DBConnection` — single JDBC configuration point, overridable via env
  vars `BOOKWISE_DB_URL`, `BOOKWISE_DB_USER`, `BOOKWISE_DB_PASSWORD`
- `Logique/` — logic layer: `Employee` (POJO), `EmployeeDAO`
- `Graphique/Acceuil` — Swing UI entry point

### atelier4-hibernate-xml — Hibernate, XML mapping

Hibernate 5.4 with `Customer.hbm.xml` on `bookwise.customer`.

### atelier4-hibernate-annotations — Hibernate, annotations + Lombok

Same DAO/test, mapping via JPA annotations and Lombok.

### atelier5-hibernate-associations — OneToMany / ManyToOne

Two independent projects, as in the workshop statement:

| Variant     | Module                      | Mapping                                                                         |
| ----------- | --------------------------- | ------------------------------------------------------------------------------- |
| XML         | `MavenOneToManyXML`         | `Employee.hbm.xml` + `Account.hbm.xml` (`<set>` / `<many-to-one>`)              |
| Annotations | `MavenOneToManyAnnotations` | `@OneToMany(mappedBy="employee")` / `@ManyToOne @JoinColumn(name="idemployee")` |

An employee has many accounts; an account belongs to a single employee via the
`idemployee` foreign key. Each test class inserts an employee with two accounts
and reads them back.

```powershell
mvn -pl atelier5-hibernate-associations/MavenOneToManyXML exec:java "-Dexec.mainClass=dao.TestOneToMany"
```

### atelier6-hibernate-inheritance — inheritance strategies

Hierarchy `Employee` -> `Regular_Employee` / `Contract_Employee`.

| Strategy                 | Module                      | Mapping                                                                      |
| ------------------------ | --------------------------- | ---------------------------------------------------------------------------- |
| Table per hierarchy      | `hierarchy-xml`             | `<subclass>`, discriminator `type` = `emp` / `reg_emp` / `con_emp`           |
| Table per hierarchy      | `hierarchy-annotations`     | `@Inheritance(SINGLE_TABLE)`, `@DiscriminatorColumn` / `@DiscriminatorValue` |
| Table per subclass       | `subclass-xml`              | `<joined-subclass>`, keys `idregular` / `idcontract`                         |
| Table per subclass       | `subclass-annotations`      | `@Inheritance(JOINED)`, `@PrimaryKeyJoinColumn`                              |
| Table per concrete class | `concreteclass-annotations` | `@Inheritance(TABLE_PER_CLASS)`, `@TableGenerator`                           |

```powershell
mvn -pl atelier6-hibernate-inheritance/hierarchy-xml exec:java "-Dexec.mainClass=dao.StoreData"
```

### atelier7-java-beans — JavaBeans

Standalone module (no external dependency) demonstrating the four property types.

| Property type                 | Class                          | Demo                               |
| ----------------------------- | ------------------------------ | ---------------------------------- |
| Simple                        | `demo.simple.MyBean`           | `demo.simple.TestMyBean`           |
| Simple (graphical)            | `demo.simple.SimpleBean`       | extends `Canvas`                   |
| Indexed                       | `demo.simple.IndexedBean`      | `demo.simple.TestIndexedBean`      |
| Indexed (variant)             | `demo.simple.GestionGrades`    | —                                  |
| Bound                         | `beans.MonBean`                | `beans.TestMonBean`                |
| Constrained                   | `beans.MonBeanContraint`       | `beans.TestMonBeanContraint`       |
| Introspection                 | `beans.TestIntrospection`      | `BeanInfo` / `Introspector`        |
| Exercise: bound counter       | `beans.compteur.CompteurBean`  | `beans.compteur.CompteurBeanTest`  |
| Exercise: constrained counter | `beans.compteur.CompteurBean2` | `beans.compteur.CompteurBean2Test` |
| Exercise: list methods        | `beans.BeanMethodLister`       | `main`                             |

```powershell
cd atelier7-java-beans
java -cp target/classes beans.TestMonBeanContraint
```

### atelier8-microservices — Spring Boot micro-service

Module `compte-service` (Spring Boot 3.2.4, Java 17, `jakarta.persistence`).

```
org.sid.compteservice
├── entities/       Compte
├── enums/          TypeCompte (COURANT, EPARGNE)
├── repositories/   CompteRepository (Spring Data JPA)
├── service/        CompteService + CompteServiceImpl
├── web/            CompteRestController
└── CompteServiceApplication.java
```

```powershell
mvn -pl atelier8-microservices/compte-service spring-boot:run
```

Runs on `http://localhost:8080` with three demo accounts inserted at startup.

| Method | URL               | Description       | Codes     |
| ------ | ----------------- | ----------------- | --------- |
| POST   | `/comptes`        | Create an account | 201       |
| GET    | `/comptes`        | List all accounts | 200       |
| GET    | `/comptes/{code}` | Get one account   | 200 / 404 |
| PUT    | `/comptes/{code}` | Update an account | 200 / 404 |
| DELETE | `/comptes/{code}` | Delete an account | 204 / 404 |

Useful URLs:

- API: `http://localhost:8080/comptes`
- H2 console: `http://localhost:8080/h2-console` (`jdbc:h2:mem:compte_db`, user `sa`, no password)
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

```powershell
curl -X POST http://localhost:8080/comptes -H "Content-Type: application/json" `
  -d '{\"solde\":7500,\"dateCreation\":\"2026-01-15\",\"type\":\"EPARGNE\"}'
curl http://localhost:8080/comptes
```

### atelier9 — Docker

Dockerfile: `atelier8-microservices/compte-service/Dockerfile`

```dockerfile
FROM eclipse-temurin:17-jre-jammy
VOLUME /tmp
COPY target/compte-service.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

> The statement uses `openjdk:17-oracle`, which is no longer maintained on
> Docker Hub. The official, maintained **Eclipse Temurin 17 JRE** image is used
> instead.

```powershell
mvn clean package -DskipTests
cd atelier8-microservices/compte-service
docker build . -t my-compte-service:v1
docker run -p 8080:8080 my-compte-service:v1
```

Docker Compose files at the repository root:

- `docker-compose.yml` — single `my-compte-service` container on port `8080`.
- `docker-compose.multi.yml` — two containers from the same image on `8080` and `8081`.

```powershell
docker compose up -d
docker compose down
docker compose -f docker-compose.multi.yml up -d
```

## Database configuration

- **atelier3**: env vars (see above); defaults are `root` with empty password.
- **atelier4**: edit `atelier4-hibernate-*/src/main/resources/hibernate.cfg.xml`
  (the URLs point to `jdbc:mysql://localhost:3306/bookwise`).
- **atelier5 / atelier6**: edit `hibernate.cfg.xml` in each project
  (defaults are `root` / `root` on `localhost:3306`).

A running MySQL server and the schemas from `sql/` are required at runtime for
ateliers 3 to 6; compilation does not need a database.

## Execution notes

- Ateliers 7, 8 and 9 were executed and verified (JavaBeans outputs match the
  statement; 2/2 Maven tests and manual checks of all five REST endpoints and
  Swagger for atelier 8; image build, container run and two-instance compose for
  atelier 9).
- Ateliers 3 to 6 compile; running their `main` methods needs a local MySQL
  instance.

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

---
## Authorship
All content in this repository (source code, SQL scripts, configuration and documentation) is my own work, created through my personal effort. No external references or third-party sources are listed here.
## Copyright
Copyright © 2026 Yassine Bouzaiene. All rights reserved.
This repository does not currently include a license. Without a license, no permission is granted to use, copy, modify or distribute the code without the author's explicit consent.
