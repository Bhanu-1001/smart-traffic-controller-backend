
package com.example.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TrafficScheduler {

    private final TrafficControllerService trafficService;

    public TrafficScheduler(
            TrafficControllerService trafficService) {
        this.trafficService = trafficService;
    }

    @Scheduled(fixedRate = 1000)
    public void updateTrafficSignals() {
        trafficService.advanceOneSecond();
    }
}
