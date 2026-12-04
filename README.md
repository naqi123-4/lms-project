# Library Management System - Software Construction Labs

This repository contains the practical work for the software construction labs. Lab 1 sets up a Maven project and verifies the Java toolchain.

## Lab 1

From `lab01_intro`, run:

```sh
mvn compile
java -cp target/classes com.hitms.lab01.HelloWorld
mvn dependency:copy-dependencies
java -cp "target/classes;target/dependency/*" com.hitms.lab01.Colors
mvn checkstyle:check
```

Requires JDK 17 or newer and Maven.
