package com.stock_scribe.producer.infra.adapter.outbound.kafka;

import com.stock_scribe.producer.application.output.ExampleOutputPort;
import org.springframework.stereotype.Component;

@Component
public class KafkaAdapter implements ExampleOutputPort {
    @Override
    public void execute() {
        // Kafka implementation here
    }
}
