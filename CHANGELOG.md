# Changelog

## 0.5.0

### Dependency upgrades

| Dependency                  | From    | To     |
|-----------------------------|---------|--------|
| Scala 2.13                  | 2.13.16 | 2.13.18 |
| Scala 3                     | 3.3.6   | 3.3.9  |
| slf4j-api                   | 1.7.30  | 2.0.20 |
| logback-classic (test only) | 1.5.18  | 1.6.8  |
| pekko-actor (test only)     | 1.0.3   | 2.0.0  |
| scalatest (test only)       | 3.2.17  | 3.2.20 |
| sbt                         | 1.10.10 | 1.13.2 |

There are no changes to the library's API.

### Possible compatibility issues

- **slf4j-api 2.x**: the logging API is source and binary compatible with 1.7.x. However, slf4j 2.x finds logging backends differently and cannot use backends written for slf4j 1.7 (e.g. logback 1.2.x, `slf4j-log4j12`). If one of those is on your classpath, slf4j warns with `No SLF4J providers were found` and **all logging is silently dropped**. Upgrade to a backend built for slf4j 2.x (e.g. logback 1.3+). Services using a current bootstrap-play are unaffected. Note that logback 1.2.x has also reached end-of-life.
- **Scala 2.13.18**: sbt fails the build if a dependency requires a newer `scala-library` than the project's `scalaVersion`. Services and libraries on Scala 2.13 need `scalaVersion` 2.13.18 or later.
- **Scala 3.3.9**: this is a patch release within the 3.3 LTS line, so no action is expected. Upgrading to 3.3.9 is still recommended.
- **Building this library (contributors only)**: the test dependencies Pekko 2.0.0 and logback 1.6.x need Java 17+ and Java 11+ respectively, so the tests must run on Java 17 or later. This doesn't affect consumers, because these are test-only dependencies.

No dependencies have moved to a different artifact (groupId/artifactId) in this release.
