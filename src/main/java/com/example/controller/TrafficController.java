package com.example.controller;

import com.example.model.TrafficStatus;
import com.example.service.TrafficControllerService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/traffic")
@CrossOrigin(origins = "*")
public class TrafficController {

    private final TrafficControllerService trafficService;

    public TrafficController(
            TrafficControllerService trafficService) {
        this.trafficService = trafficService;
    }

    // Get current traffic status
    @GetMapping("/status")
public TrafficStatus getStatus() {
    return trafficService.getStatus();
}

    // Activate or deactivate emergency override
    @PostMapping("/emergency")
    public TrafficStatus emergency(
            @RequestParam boolean active) {

        trafficService.setEmergencyOverride(active);
        return trafficService.getStatus();
    }

    // Request pedestrian crossing
    @PostMapping("/pedestrian")
    public TrafficStatus pedestrian() {

        trafficService.requestPedestrianCrossing();
        return trafficService.getStatus();
    }
}
