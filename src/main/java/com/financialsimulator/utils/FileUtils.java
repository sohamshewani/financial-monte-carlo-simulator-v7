package com.financialsimulator.utils;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class FileUtils {
    public static List<String> readLinesFromFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("File not found: " + filePath);
        }
        List<String> lines = java.util.Arrays.asList(java.nio.file.Files.readAllLines(file.toPath()));
        return lines;
    }
}