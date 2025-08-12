package com.delivery.locationsender.controller;

import com.delivery.locationsender.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/location")
public class KafkaController {


    @Autowired
    private KafkaService kafkaService;



    @PostMapping
    public ResponseEntity<String> updateLocation() {
        String lastLocation = null;

        for (int i = 0; i < 1000; i++) {
            String location = "(" + (Math.random() * 100) + " , " + (Math.random() * 100) + ")";
            kafkaService.updateLocation(location);
            lastLocation = location; // keep the last generated location
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("1000 locations sent to Kafka. Last location: " + lastLocation);
    }


}
