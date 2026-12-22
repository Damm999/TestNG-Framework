# The Internet practice suite

The default Maven TestNG suite runs five independent Selenium scenarios
against https://the-internet.herokuapp.com: valid login and logout, invalid
password, checkboxes, dropdown, and adding and removing an element.
The public site supplies the demonstration credentials used in the tests.

## Run

Install Java 17 or newer, Maven and a supported browser (Edge by default). Run:

```sh
mvn test
```

Selenium Manager can obtain the driver. If your environment requires an
installed driver matching Edge, pass its path:

```sh
mvn "-Dwebdriver.edge.driver=C:/tools/msedgedriver.exe" test
```

## Configuration

JVM properties override environment variables. Values are validated at startup.

| Property | Environment | Default |
|---|---|---|
| `specweft.browser` | `SPECWEFT_BROWSER` | `edge` (`chrome`, `firefox`) |
| `specweft.headless` | `SPECWEFT_HEADLESS` | `true` |
| `specweft.baseUrl` | `SPECWEFT_BASE_URL` | `https://the-internet.herokuapp.com` |
| `specweft.waitSeconds` | `SPECWEFT_WAIT_SECONDS` | `15` |
| `specweft.pageLoadSeconds` | `SPECWEFT_PAGE_LOAD_SECONDS` | `30` |
| `specweft.screenshots` | `SPECWEFT_SCREENSHOTS` | `always` (`failure`, `off`) |

Example: `mvn "-Dspecweft.browser=chrome" "-Dspecweft.headless=false" test`.
The earlier `practice.baseUrl` and `practice.headless` properties remain
available as fallbacks. The suite starts a fresh browser for each test and
keeps sessions in thread local storage. Browser sessions are closed after each
test, including failures.

## Structure

- `FrameworkConfig`: validated runtime settings.
- `DriverFactory`: browser creation and timeouts.
- `BaseUiTest`: per-test lifecycle, screenshot capture and cleanup.
- `com.practice.pages`: page interactions and locators.
- `PracticeSiteTest`: scenarios and assertions.

The older test classes remain available for reference and retain their
original lifecycle. They have not been migrated to the new parallel-safe base.

## Specweft report

After the suite, import the TestNG XML and allow attachments under the
project directory:

```sh
npx specweft-report generate --input target/surefire-reports/testng-results.xml --format testng --project TheInternet --track Web --attachment-root . --output specweft-report.html
```

Use a Specweft version that supports `specweft:screenshot:` reporter lines.
Screenshots are saved under `target/specweft-evidence` and embedded when
within the report limits. TestNG's timestamp format may include an ambiguous
timezone abbreviation; use ISO 8601 timestamps with an explicit offset in
a copy of the XML if Specweft warns that the start date is invalid.
