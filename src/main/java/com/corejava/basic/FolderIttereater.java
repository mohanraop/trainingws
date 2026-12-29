package com.corejava.basic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

/** Recursively prints every regular file under a directory. */
public class FolderIttereater {

    public static void printFolder(Path dirPath) throws IOException {
        // Files.walk holds open directory handles, so the stream must be closed.
        try (Stream<Path> paths = Files.walk(dirPath)) {
            paths.filter(Files::isRegularFile)
                    .map(Path::toAbsolutePath)
                    .forEach(System.out::println);
        }
    }

    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length > 0 ? args[0] : System.getProperty("java.home"));
        printFolder(path);
    }
}
