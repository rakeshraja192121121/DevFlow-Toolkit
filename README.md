# DevFlow-Toolkit

A Java CLI that checks common project conventions and produces a Markdown report.

## Requirements
Java 21 and Maven 3.9+.

## Build and run
```sh
mvn verify
java -jar target/devflow-toolkit-0.1.0.jar /path/to/project --output report.md
```
The output file must not already exist. Use `--help` for options.

## Checks
README.md, LICENSE, .gitignore, a GitHub Actions or GitLab CI location, a Maven/Gradle manifest, and src/test. Each present item contributes one point. Checks inspect paths only, not content or correctness. The score is a convention checklist, not a measure of software quality.

## Contributing
Open an issue describing a proposed check or submit a pull request with tests. Run `mvn verify` before submitting.

## License
MIT; see LICENSE.
