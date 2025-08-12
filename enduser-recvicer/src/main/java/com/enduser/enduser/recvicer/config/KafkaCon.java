package com.enduser.enduser.recvicer.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaCon {

@KafkaListener(topics = Aconstant.LOCATION,groupId = Aconstant.GROUP)
    public  void  updateloc(String value){
        System.out.println(value);
    }
}
