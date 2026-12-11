package com.yetnt;

import com.formdev.flatlaf.FlatDarkLaf;
import com.yetnt.ui.Window;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    /**
     * The name of this, is intentionally long.
     * My code, my rules.
     */
    public static String HARD_CODED_PATH_TO_MY_TEST_FILE = "C:\\Users\\ACER\\Documents\\code\\bitforce\\src\\main\\resources\\poop.j3p";
    public static Window window;

    public static void main(String[] args) {
        Path filePath = null;
        boolean noInput = false;
        if (args.length == 0) {
            noInput = true;
        }
        else filePath = Paths.get(args[0]);
        if (!noInput && !filePath.toFile().exists()) {
            System.out.println("So like i cant find " + filePath.toAbsolutePath());
            return;
        }
        try {
            FlatDarkLaf.setup();
            window = new Window(filePath == null ? null : Files.readAllBytes(filePath), filePath == null ? "none" : filePath.toAbsolutePath().toString());
            window.setVisible(true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @NotNull
    public static String format(byte b) {
        return
                String.format("%8s", Integer.toBinaryString(b & 0xFF)).replace(' ', '0').replaceAll("(.{2})", "$1 ").trim() + " "
        // print as hex
        + " - " + String.format("%02X ", b) +
        // print as UTF-8

        " - " + new String(new byte[]{b}, StandardCharsets.UTF_8)
                + "\n";
    }

    @NotNull
    @Contract(pure = true)
    public static String format2(byte b) {
        return
                String.format("%02X", b) + " ";
    }
}