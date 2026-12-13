# InkedLin Server

InkedLin is a Java server for a professional-networking application. It models profiles, education and contact details, posts and comments, messaging, jobs, follows, and hashtags.

- **Team** · Arvin Amirhosseini and Arian Kheirandish

## What it does

- Exposes HTTP handlers for profile data, education, contact information, posts, comments, follows, messages, jobs and hashtags.
- Organizes request handling, domain models, access tokens and PostgreSQL operations into separate Java packages.
- Uses token-related middleware and a local database configuration that can be supplied through environment variables.

## Architecture

- `pom.xml` declares the Maven dependencies and Java compiler settings.
- `src/main/java/Com/Arvian/Server.java` is the HTTP entry point.
- The controller and handler packages route network requests to the persistence layer.
- The data-access package contains the PostgreSQL data operations.
- The JWT package handles application tokens.

## Build and run

Use the Java version specified in `pom.xml`, Maven, and a local PostgreSQL test database. Set `INKEDLIN_JDBC_URL`, `INKEDLIN_DB_USER`, and `INKEDLIN_DB_PASSWORD` for that database. The legacy token helper also accepts `INKEDLIN_LEGACY_KEY` for local tests.

Run `mvn package` from the root, then launch `Com.Arvian.Server` with its Maven runtime classpath. Read the route definitions and DAO methods for the expected database tables and request shapes. The server requires a PostgreSQL schema. This repository does not include a database dump.

## Project history

The repository retains authorship from the [InkedLin server repository](https://github.com/Arvin-amh/InkedLin). The desktop client is documented with the final project.
