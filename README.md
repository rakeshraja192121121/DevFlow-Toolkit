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

## CI score threshold
To fail a CI job when fewer than 80% of conventions are present:

```sh
java -jar target/devflow-toolkit-0.1.0.jar . --output report.md --min-score 80
```

The optional threshold is an integer from 0 to 100. The CLI writes the report even if the score is below the threshold, then exits with status 1. Invalid thresholds exit with status 2. Use a fresh output path for each run; existing files are not overwritten.

## Checks
README.md, LICENSE, .gitignore, a GitHub Actions or GitLab CI location, a Maven/Gradle manifest, and src/test. Each present item contributes one point. Checks inspect paths only, not content or correctness. The score is a convention checklist, not a measure of software quality.

## Contributing
Open an issue describing a proposed check or submit a pull request with tests. Run `mvn verify` before submitting.

## License
MIT; see LICENSE.
