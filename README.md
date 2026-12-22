# TestNG automation framework

A Java 17, Maven, Selenium and TestNG framework for browser automation. The
included practice suite exercises [The Internet](https://the-internet.herokuapp.com)
and can export screenshots for a [Specweft](https://github.com/Damm999/html-repo)
HTML report.

## Quick start

1. Install JDK 17 or newer, Maven and Edge, Chrome or Firefox.
2. Clone this repository and open a terminal in its root.
3. Run the suite:

```sh
mvn test
```

The default is headless Edge. Selenium Manager resolves the browser driver when
needed; the browser must be installed and the machine must be able to reach
the practice site and dependency repositories.

```sh
mvn "-Dspecweft.browser=chrome" test
mvn "-Dspecweft.browser=firefox" "-Dspecweft.headless=false" test
```

For a driver already installed locally, use the matching Selenium property,
for example `-Dwebdriver.edge.driver=C:/tools/msedgedriver.exe`. The driver
must match the browser.

## What runs

The default Maven suite (`testNG-p.xml`) runs five independent scenarios:

| Scenario | Group |
|---|---|
| Valid login and logout | sanity, authentication |
| Invalid password | regression, authentication |
| Checkbox toggling | regression, forms |
| Dropdown selection | regression, forms |
| Add and remove an element | sanity, elements |

Each test gets a fresh browser session. `testNG.xml` is also available for IDE
runs. See [PRACTICE_SUITE.md](PRACTICE_SUITE.md) for suite details.

## Configuration

Set JVM properties with `-D` or use environment variables. A JVM property
takes precedence over the corresponding environment variable.

| JVM property | Environment variable | Default / allowed values |
|---|---|---|
| `specweft.browser` | `SPECWEFT_BROWSER` | `edge`; `chrome`, `firefox` |
| `specweft.headless` | `SPECWEFT_HEADLESS` | `true`; `false` |
| `specweft.baseUrl` | `SPECWEFT_BASE_URL` | `https://the-internet.herokuapp.com` |
| `specweft.waitSeconds` | `SPECWEFT_WAIT_SECONDS` | `15`; integer 1–600 |
| `specweft.pageLoadSeconds` | `SPECWEFT_PAGE_LOAD_SECONDS` | `30`; integer 1–600 |
| `specweft.screenshots` | `SPECWEFT_SCREENSHOTS` | `always`; `failure`, `off` |

The URL must be HTTP(S), without credentials, query or fragment. A replacement
site must provide the same routes and elements as the practice site.
`practice.baseUrl` and `practice.headless` are legacy fallbacks. Invalid
settings fail at startup with an explanatory exception.

```sh
mvn "-Dspecweft.browser=chrome" "-Dspecweft.screenshots=failure" test
```

## Reports and screenshots

Maven writes TestNG and Surefire output under `target/surefire-reports/`.
Screenshots are saved in `target/specweft-evidence/` according to the setting
above. Each captured screenshot is linked in TestNG reporter output using
`specweft:screenshot:<path>`. The marker in the console is expected.

With Node.js and a compatible version of Specweft installed, generate the
standalone HTML dashboard from the repository root:

```sh
npx specweft-report generate --input target/surefire-reports/testng-results.xml --format testng --project TheInternet --track Web --attachment-root . --output specweft-report.html
```

Open `specweft-report.html` in a browser. Use the overview, runs and trends
views to inspect results; expand a test to view its evidence. The report tool
must support TestNG screenshot markers. If a timestamp warning occurs, see
[PRACTICE_SUITE.md](PRACTICE_SUITE.md) for guidance. Generated output is ignored
by Git.

## Framework layout

- `src/main/java/com/config`: validated runtime settings.
- `src/main/java/com/driver`: Selenium driver creation and compatibility facade.
- `src/test/java/com/practice`: browser lifecycle and page objects.
- `src/test/java/com/testing`: active test scenarios.
- `src/main/java/com/reporting` and `com/utils`: legacy reporting and utilities.

Add new scenarios to the test package, extend `BaseUiTest`, and keep locators
and waits in page objects. Add the test class to the TestNG suite if needed.

## Dependency maintenance

Dependencies are pinned in `pom.xml`. Review Maven Central releases and security
advisories regularly, including transitive dependencies. Run
`mvn dependency:tree` to inspect the resolved graph. The legacy Log4j 1
implementation has been replaced with JDK logging. Surefire is held on 3.5.x
because this project uses TestNG suite XML files.

## Continuous integration

GitHub Actions runs the suite on Ubuntu with Java 17 and headless Chrome on
pull requests to and pushes to `master`. The workflow requires network access
to Maven and the public practice site. A site outage or browser startup problem
can fail the run; inspect the TestNG results and screenshot path in the log.
The workflow currently does not upload generated reports as artifacts.
