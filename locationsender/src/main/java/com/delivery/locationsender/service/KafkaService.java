package com.delivery.locationsender.service;

import com.delivery.locationsender.config.AppConstant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

private Logger logger = LoggerFactory.getLogger(KafkaService.class);
    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;


    public  boolean updateLocation(String location){
                        this.kafkaTemplate.send(AppConstant.LOCATION,location);
                        logger.info("-----------------sent location to boy-------------");
                        return  true;
    }
}
