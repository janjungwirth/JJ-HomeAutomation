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
    public String publish(@RequestParam(required = true) String topic, @RequestParam(required = true) String message) throws MqttException {
        if(topic.isEmpty() || message.isEmpty() || topic.contains(" ")) {
            return "Invalid topic or message";
        }

        mqttService.publish(topic, message);
        return "Message sent to " + topic;
    }

    @GetMapping("/subscribe")
    public String subscribe(@RequestParam(required = true) String topic) throws MqttException {
        if(topic.isEmpty() ||  topic.contains(" ")) {
            return "Invalid topic";
        }

        mqttService.subscribe(topic);
        return "Subscribed to " + topic;
    }
}
