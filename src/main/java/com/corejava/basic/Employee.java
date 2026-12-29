package com.corejava.basic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Lombok {@code @Data} bean: generates equals/hashCode on {@code name} (see HashEqualContract). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private String name;
}
