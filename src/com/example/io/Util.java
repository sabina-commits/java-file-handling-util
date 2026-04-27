package com.example.io;

import java.io.File;

public class Util {

    private static final String BASE_PATH = "documents/io";

    public static void createBaseFolder() {
        new File(BASE_PATH).mkdirs();
    }

    public static void createFolder(String name) {
        new File(BASE_PATH + "/" + name).mkdir();
    }

    public static void createNested(String path) {
        new File(BASE_PATH + "/" + path).mkdirs();
    }

    public static void printStructure() {
        print(new File(BASE_PATH), 0);
    }

    private static void print(File file, int level) {
        for (int i = 0; i < level; i++) System.out.print("  ");
        System.out.println(file.getName());

        if (file.isDirectory()) {
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    print(f, level + 1);
                }
            }
        }
    }

    public static void deleteFolder(String name) {
        File f = new File(BASE_PATH + "/" + name);

        if (f.isDirectory() && f.list().length > 0) {
            System.out.println("Boş deyil!");
            return;
        }

        f.delete();
    }
}