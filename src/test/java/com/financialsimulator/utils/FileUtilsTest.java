package com.financialsimulator.utils;

import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FileUtilsTest {
    @Test
    public void testReadLinesFromFile() throws IOException {
        String filePath = "src/test/resources/testfile.txt";
        FileUtils fileUtils = new FileUtils();

        List<String> lines = fileUtils.readLinesFromFile(filePath);
        assertEquals(2, lines.size());
    }
}