# TestNG automation framework

Selenium and TestNG browser tests for [The Internet](https://the-internet.herokuapp.com).
The default suite covers authentication, forms and element interactions.

## Run locally

Install Java 17+, Maven and Edge, Chrome or Firefox. Selenium Manager resolves
the driver when one is not provided.

```sh
mvn test
mvn "-Dspecweft.browser=chrome" test
```

See [PRACTICE_SUITE.md](PRACTICE_SUITE.md) for configuration, browser options,
screenshots and generating a Specweft report.

## Layout

- `src/main/java/com/config`: validated framework settings.
- `src/main/java/com/driver`: browser factory and compatibility facade.
- `src/test/java/com/practice`: browser lifecycle and page objects.
- `src/test/java/com/testing`: test scenarios.
- `testNG-p.xml`: suite used by Maven; `testNG.xml` is available for IDE runs.

The older `AppTest` and `AppTest2` classes remain for reference and are not
included in the default suite.
