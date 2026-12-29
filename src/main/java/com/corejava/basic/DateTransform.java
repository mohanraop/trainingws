package com.corejava.basic;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Optional;

/**
 * Normalises dates given as {@code yyyy/MM/dd}, {@code dd/MM/yyyy} or {@code MM-dd-yyyy} to {@code yyyyMMdd};
 * inputs in any other format are dropped. Uses strict {@code java.time} parsing (thread-safe, no lenient roll-over).
 */
public class DateTransform {

    private static final List<DateTimeFormatter> INPUT_FORMATS = List.of(
            strict("uuuu/MM/dd"),
            strict("dd/MM/uuuu"),
            strict("MM-dd-uuuu"));

    private static DateTimeFormatter strict(String pattern) {
        return DateTimeFormatter.ofPattern(pattern).withResolverStyle(ResolverStyle.STRICT);
    }

    public static List<String> transformDateFormat(List<String> dates) {
        return dates.stream()
                .map(DateTransform::parseAny)
                .flatMap(Optional::stream)
                .map(DateTimeFormatter.BASIC_ISO_DATE::format)
                .toList();
    }

    private static Optional<LocalDate> parseAny(String input) {
        for (DateTimeFormatter format : INPUT_FORMATS) {
            Optional<LocalDate> date = parseDate(input, format);
            if (date.isPresent()) {
                return date;
            }
        }
        return Optional.empty();
    }

    public static Optional<LocalDate> parseDate(String input, DateTimeFormatter format) {
        try {
            return Optional.of(LocalDate.parse(input, format));
        } catch (DateTimeParseException e) {
            return Optional.empty();
        }
    }

    public static void main(String[] args) {
        transformDateFormat(List.of("2010/02/20", "19/12/2016", "11-18-2012", "20130720"))
                .forEach(System.out::println);
    }
}
