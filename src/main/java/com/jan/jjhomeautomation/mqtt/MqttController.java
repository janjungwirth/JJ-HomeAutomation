package com.jan.jjhomeautomation.mqtt;

import org.eclipse.paho.client.mqttv3.MqttException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mqtt")
public class MqttController {

    private final MqttService mqttService;

    public MqttController(MqttService mqttService) {
        this.mqttService = mqttService;
    }

    @PostMapping("/publish")
    public String publish(@RequestParam String topic, @RequestParam String message) throws MqttException {
        mqttService.publish(topic, message);
        return "Message sent to " + topic;
    }

    @GetMapping("/subscribe")
    public String subscribe(@RequestParam String topic) throws MqttException {
        mqttService.subscribe(topic);
        return "Subscribed to " + topic;
    }
}
