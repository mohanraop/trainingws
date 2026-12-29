package com.corejava.basic;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Appends a new column to an existing CSV file with Apache Commons CSV.
 * The whole file is read into memory first, so it can be rewritten in place.
 */
public class CSVColumnWriter {

    public static void main(String[] args) {
        Path csvFile = Path.of(args.length > 0 ? args[0] : "path/to/your/file.csv");
        try {
            addColumn(csvFile, "NewColumn", generateNewColumnData());
            System.out.println("Data written successfully to the CSV file.");
        } catch (IOException e) {
            System.err.println("Could not update " + csvFile + ": " + e);
        }
    }

    /**
     * Adds {@code header} as the last column. Row {@code i} gets {@code values.get(i)},
     * or an empty cell when there are fewer values than rows.
     */
    public static void addColumn(Path csvFile, String header, List<String> values) throws IOException {
        List<String> headers;
        List<CSVRecord> records;
        try (Reader reader = Files.newBufferedReader(csvFile);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader().setSkipHeaderRecord(true).get().parse(reader)) {
            headers = new ArrayList<>(parser.getHeaderNames());
            records = parser.getRecords();
        }
        headers.add(header);

        CSVFormat outFormat = CSVFormat.DEFAULT.builder().setHeader(headers.toArray(String[]::new)).get();
        try (Writer writer = Files.newBufferedWriter(csvFile);
             CSVPrinter printer = new CSVPrinter(writer, outFormat)) {
            for (int i = 0; i < records.size(); i++) {
                List<String> row = new ArrayList<>(records.get(i).toList());
                row.add(i < values.size() ? values.get(i) : "");
                printer.printRecord(row);
            }
        }
    }

    private static List<String> generateNewColumnData() {
        return List.of("Value 1", "Value 2", "Value 3");
    }
}
