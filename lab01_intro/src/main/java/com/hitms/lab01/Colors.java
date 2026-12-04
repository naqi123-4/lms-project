package com.hitms.lab01;

import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

public class Colors {
    public static void main(String[] args) {
        System.setProperty("jansi.mode", "force");
        AnsiConsole.systemInstall();
        try {
            System.out.println(Ansi.ansi().fg(Ansi.Color.GREEN)
                    .a("Hello, Software Construction!").reset());
        } finally {
            AnsiConsole.systemUninstall();
        }
    }
}
