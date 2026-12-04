# Library Management System

A Java project for building a library management system. The project contains book and member records, a library stock service, and reusable title, date, score, and price utilities. The application demonstrates these classes with sample data.

## Requirements

- JDK 17 or newer
- Apache Maven

## Build and run

```sh
mvn compile
java -cp target/classes com.hitms.lms.Main
```

Run the style checks with `mvn checkstyle:check`. The project uses the Google Java Style configuration provided by the Maven Checkstyle plugin.

`HelloWorld` and `Colors` are small console examples. To run the color example on Windows:

```sh
mvn dependency:copy-dependencies
java -cp "target/classes;target/dependency/*" com.hitms.lms.Colors
```

The source is organized into `model`, `service`, and `util` packages. The library service adds books and tracks available copies when they are issued or returned.
