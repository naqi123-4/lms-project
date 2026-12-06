# LMS Maintenance Guide

## Requirements

Install JDK 17 or newer and Maven, and make sure `java` and `mvn` are on the PATH.

## Build and test

From the project root, run:

```sh
mvn clean install
mvn test
mvn checkstyle:check
```

The JUnit tests cover circulation and fine boundaries. GitHub Actions runs the test suite on pushes to main and pull requests targeting main.

## Run

```sh
java -cp target/classes com.hitms.lms.Main
```

Main runs a fixed console demonstration. It does not provide interactive menus or persistent storage. It writes progress to `app.log` in the working directory.

## API documentation

```sh
mvn javadoc:javadoc
```

Open `target/site/apidocs/index.html` in a browser. Generated files under `target/` are not tracked by Git.

## Extending the project

- `LibraryService` tracks book availability by ISBN and adds registered books to the shared in-memory `LibraryDatabase`. A new service instance has its own stock and member maps.
- Add a `LibraryItem` subtype and register it in `LibraryItemFactory` when introducing another catalogue item type. The factory uses `Unknown` as the author when it creates a book because its three-argument API does not receive an author.
- `Loan` calls its observers when `notifyOverdue()` is invoked after the due date; it does not schedule notifications or send real emails by itself.
- Update Javadoc and tests when changing public behavior. Run the test and style checks before pushing.
