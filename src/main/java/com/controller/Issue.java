package com.controller;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.OptionalLong;

import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_EMPTY;
import static com.fasterxml.jackson.annotation.JsonInclude.Include.NON_NULL;

/**
 * Demonstrates how Jackson 3 treats null and empty {@link Optional} values when serializing.
 * <p>
 * Jackson 3 ships java.time and Optional support in jackson-databind itself, so no extra
 * modules are registered, and dates are written as ISO strings rather than timestamps by default.
 */
public class Issue {

    private static final String DATETIME_FORMAT = "dd-MM-yyyy HH:mm";

    static final JsonMapper MAPPER = JsonMapper.builder()
            .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .changeDefaultPropertyInclusion(incl -> incl.withValueInclusion(NON_NULL))
            // Empty Optionals are dropped just like nulls.
            .withConfigOverride(Optional.class,
                    o -> o.setIncludeAsProperty(JsonInclude.Value.construct(NON_EMPTY, null)))
            .withConfigOverride(OptionalLong.class,
                    o -> o.setIncludeAsProperty(JsonInclude.Value.construct(NON_EMPTY, null)))
            .withConfigOverride(LocalDateTime.class,
                    o -> o.setFormat(JsonFormat.Value.forPattern(DATETIME_FORMAT)))
            .build();

    public static void main(String[] args) {
        var model = new Model(OptionalLong.empty(), null, Optional.empty(), null);
        var model1 = new Model1(null, "test");

        System.out.println(MAPPER.writeValueAsString(model));                // {}
        System.out.println(MAPPER.writeValueAsString(Optional.of(model1)));  // {"type":"test"}
    }

    record Model1(Long order, String type) {
    }

    record Model(OptionalLong id, Long order, Optional<String> name, String type) {
    }
}
