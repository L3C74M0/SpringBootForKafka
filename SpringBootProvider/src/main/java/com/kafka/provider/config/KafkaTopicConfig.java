package com.kafka.provider.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic generateTopic() {

        Map<String, String> configurations = new HashMap<>();

        configurations.put(TopicConfig.CLEANUP_POLICY_CONFIG, TopicConfig.CLEANUP_POLICY_DELETE);  //COMPACT mantiene el más actual, por si se manda el mismo mensaje
        configurations.put(TopicConfig.RETENTION_MS_CONFIG, "8640000");  //Tiempo de retencion de mensajes, sino se configura nunca se borran
        configurations.put(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824"); //Tamaño maximo de segmentos en bytes - 1GB
        configurations.put(TopicConfig.MAX_MESSAGE_BYTES_CONFIG, "20480"); //Tamaño maximo de cada mensaje Por defecto 1MB


        return TopicBuilder.name("nombreTopic")
        .partitions(2)
        .replicas(2)
        .configs(configurations)
        .build();
    }

}
