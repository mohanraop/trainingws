package com.model;

import lombok.Data;
import lombok.NoArgsConstructor;

/** JSON payload describing a component registered through {@code /registery}. */
@Data
@NoArgsConstructor
public class InputRequest {

    private String compName;
    private String service;
    private String ipAddress;
    private String dnsName;
    private String portNumber;
    private String desc;
}
