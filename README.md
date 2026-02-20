ctviewer_group16
=================

Project overview
----------------
ctviewer_group16 is a Java multi-module Maven project created at Hochschule Heilbronn for processing and visualizing CT data. The project is modular and aims to provide conversion utilities, logging support, a Swing-based desktop UI, runtime startup logic, and shared API types.

Modules
-------
- ct-logger — logging helpers and infrastructure.
- ct-converter — conversion logic for CT datasets.
- ct-swing-ui — Swing-based desktop user interface.
- ct-runtime — application entry point and runtime integration (produces the executable/shaded JAR).
- ct-api — shared interfaces, DTOs and API types.

Prerequisites
-------------
- Java 17 (Eclipse Temurin or OpenJDK recommended)
- Maven 3.6+
- Optional: Docker (for building/running container images)

Note: The root POM and Dockerfile target Java 17. Some module POMs may contain specific compiler settings; adjust your JDK accordingly.

Build
-----
Build the entire multi-module project and create artifacts (including the shaded JAR):

PowerShell:

```powershell
mvn clean package
```

Bash / Unix:

```bash
mvn clean package
```

The executable shaded JAR is typically located at `ct-runtime/target/ct-runtime-1.0-SNAPSHOT-shaded.jar` after a successful package.

Running unit tests
------------------
Unit tests use JUnit 5. Run tests with:

PowerShell / Bash:

```powershell
mvn test
```

Make sure tests pass locally before opening a pull request.

Run the application
-------------------
Run the shaded JAR from the `ct-runtime` module:

PowerShell:

```powershell
java -jar .\ct-runtime\target\ct-runtime-1.0-SNAPSHOT-shaded.jar
```

Bash:

```bash
java -jar ct-runtime/target/ct-runtime-1.0-SNAPSHOT-shaded.jar
```

Docker (example)
-----------------
Build the image (multi-stage Dockerfile is provided):

```bash
docker build -t ctviewer_group16:latest .
```

Run the container (adjust runtime arguments or ports as needed):

```bash
docker run --rm -it ctviewer_group16:latest
```

Note: The project contains a Swing UI; running a graphical desktop application inside a container requires X11 forwarding or a compatible display solution. The Docker setup is primarily useful for CLI/service variants.

Continuous Integration
----------------------
A `.gitlab-ci.yml` is included to run build and tests on GitLab CI. The CI image and pipeline stages build, test and package the modules and publish JUnit reports.

Javadoc
-------
Generate API documentation locally:

```bash
mvn javadoc:aggregate
# or for a single module
mvn -pl ct-api javadoc:javadoc
```

Generated documentation appears under `**/target/site/apidocs` for each module.

Contributing & Development
--------------------------
- Follow existing code style and package layout.
- Provide JavaDoc for public classes and methods where appropriate.
- Write unit tests (JUnit 5). Mockito is not used in current tests.
- Run `mvn clean package` and `mvn test` locally before committing.

Developer pre-PR checklist
--------------------------
- [ ] Code compiles: `mvn clean package`.
- [ ] All unit tests pass: `mvn test`.
- [ ] Public classes and methods have JavaDoc where needed.
- [ ] No secrets or sensitive information are committed.
- [ ] PR description clearly explains the change and any migration steps.

Troubleshooting (common issues)
-------------------------------
- Wrong Java version: run `java -version` and ensure Java 17 is active.
- Missing dependencies: run `mvn -U clean package` to refresh snapshots.
- GUI does not appear in Docker: Swing requires a display. Use X11 forwarding or run the app on the host for GUI testing.

License & contact
------------------
License: MIT (placeholder — update as needed)

If you have questions or find issues, please open an issue in this repository or contact the maintainers listed in the POM.

Further notes
-------------
This README provides a practical starting point. If you want, I can also add a `CONTRIBUTING.md`, PR template, or a short developer onboarding guide. If you prefer a different Java target or specific license, tell me and I will update the README accordingly.

Good luck and happy coding!
