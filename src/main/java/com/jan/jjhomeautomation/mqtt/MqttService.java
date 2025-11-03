package com.jan.jjhomeautomation.mqtt;

import org.eclipse.paho.client.mqttv3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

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
        System.out.println("Published to " + topic + ": " + payload);
    }

    public void subscribe(String topic) throws MqttException {
        client.subscribe(topic, (t, msg) -> {
            System.out.println("Received on " + t + ": " + new String(msg.getPayload()));
        });
    }

    // Optional: auto-subscribe to default topic on startup
    public void init() throws MqttException {
        subscribe(defaultTopic);
    }
}
