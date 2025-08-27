package com.stock_scribe.producer.application.usecase;


import com.stock_scribe.producer.application.intput.ExampleInputPort;
import com.stock_scribe.producer.application.output.ExampleOutputPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ExampleService implements ExampleInputPort {

    private final ExampleOutputPort exampleOutputPort;

    @Override
    public void execute() {
        exampleOutputPort.execute();
    }
}
