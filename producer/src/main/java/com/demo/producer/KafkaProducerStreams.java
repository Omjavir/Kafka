package com.demo.producer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Supplier;

@Configuration
public class KafkaProducerStreams {
    @Bean
    public Supplier<RiderLocation> sendRiderLocation() {
        return () -> {
            RiderLocation location = new RiderLocation("uber_288", 329.98, 139.23);
            System.out.println("Sending Rider Location: " + location.getRiderId());
            return location;
        };
    }
}
