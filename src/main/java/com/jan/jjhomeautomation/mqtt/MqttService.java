package com.jan.jjhomeautomation.mqtt;

import lombok.extern.log4j.Log4j2;
import org.eclipse.paho.client.mqttv3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class MqttService {

    private final MqttClient client;

    @Value("${mqtt.topic}")
    private String defaultTopic;

    public MqttService(MqttClient client) {
        this.client = client;
    }

    public void publish(String topic, String payload) throws MqttException {
        MqttMessage message = new MqttMessage(payload.getBytes());
        message.setQos(0);
        client.publish(topic, message);
        log.info("Published to {}: {}", topic, payload);
    }

    public void subscribe(String topic) throws MqttException {
        client.subscribe(topic, (t, msg) -> {
            log.info("Received on {}: {}",  t, new String(msg.getPayload()));
        });
    }

    // Optional: auto-subscribe to default topic on startup
    public void init() throws MqttException {
        subscribe(defaultTopic);
    }
}
