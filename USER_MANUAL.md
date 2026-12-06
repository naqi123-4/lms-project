# Library Management System - User Guide

## Start the demonstration

Install JDK 17 or newer and Maven. In a terminal opened in the project folder, run:

```sh
mvn compile
java -cp target/classes com.hitms.lms.Main
```

## Read the output

The program prints a sample catalogue, loan periods, an overdue notice and a fine. It then demonstrates issuing and returning a book, looking up a member, and running several utility calculations. The last line identifies the sample member. Progress messages are also written to `app.log` in the project folder.

This version runs a fixed demonstration and exits. It does not offer menus or save catalogue data between runs. To change the demonstration data, edit `Main.java`, then compile and run again.
