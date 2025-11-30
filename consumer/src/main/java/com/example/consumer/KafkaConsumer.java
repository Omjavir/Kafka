//package com.example.consumer;
//
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
//@Component
//public class KafkaConsumer {
//
////    @KafkaListener(topics = "userTopic", groupId = "newGroup1")
////    public void listen1(String message){
////        System.out.println("Message received 1: " + message);
////    }
////
////    @KafkaListener(topics = "userTopic", groupId = "newGroup2")
////    public void listen2(String message){
////        System.out.println("Message received 2: " + message);
////    }
//
//    @KafkaListener(topics = "riderTopic", groupId = "rider-group")
//    public void listenRiderLocation(RiderLocation location){
//        System.out.println("Location update from " + location.getRiderId() + " -> " + location.getLatitude()+", "+ location.getLongitude());
//    }
//}
