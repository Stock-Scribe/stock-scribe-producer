package com.stock_scribe.producer.infra.adapter.inbound.rest;

import com.stock_scribe.producer.application.intput.ExampleInputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/example")
public class ExampleController {

    private final ExampleInputPort exampleInputPort;


    @PostMapping("/endpoint")
    public String exampleEndpoint() {
        exampleInputPort.execute();
        return "Example response";
    }
}
