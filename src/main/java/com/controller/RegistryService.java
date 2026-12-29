package com.controller;

import com.model.InputRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Stub component-registry endpoints under {@code /registery}. */
@RestController
@RequestMapping("/registery")
public class RegistryService {

    private static final Logger log = LoggerFactory.getLogger(RegistryService.class);

    @PostMapping(path = "/saveComponent", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void saveService(@RequestBody InputRequest inputRequest) {
        log.info("Received component registration for {}", inputRequest.getCompName());
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public InputRequest getAll() {
        InputRequest inputRequest = new InputRequest();
        inputRequest.setService("test");
        return inputRequest;
    }
}
