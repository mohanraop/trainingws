package com.corejava.basic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Lombok {@code @Data} bean: generates equals/hashCode over all fields (see HashEqualContract). */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    private String name;
    private Integer m1;
    private Integer m2;
}
