package com.demo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class KafkaProducer {

//    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaTemplate<String, RiderLocation> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message){
//        kafkaTemplate.send("userTopic", message);
        RiderLocation location = new RiderLocation("ola_989", 28.20, 32.25);
        kafkaTemplate.send("riderTopic", location);
//        return "Message send " + message;
        return "Location Updated " + location.getRiderId();
    }
}
