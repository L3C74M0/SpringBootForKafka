
package com.kafka.consumer.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConsumerListener {

    private Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerListener.class);

    @KafkaListener(topics = {"nombreTopic"}, groupId = "my-group-id") //Pueden ser varios //Puedo agrupar varios consumidores con el groupid
    public void Listener(String message){
        LOGGER.info("Mensaje Recibido: " + message);
    }

}
