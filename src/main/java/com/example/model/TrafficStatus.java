
package com.example.model;

public class TrafficStatus {

    private TrafficState currentState;
    private TrafficSignal roadA;
    private TrafficSignal roadB;
    private boolean emergencyActive;
    private boolean pedestrianActive;
    private int remainingTime;

    public TrafficStatus(TrafficState currentState,
                         TrafficSignal roadA,
                         TrafficSignal roadB,
                         boolean emergencyActive,
                         boolean pedestrianActive,
                         int remainingTime) {

        this.currentState = currentState;
        this.roadA = roadA;
        this.roadB = roadB;
        this.emergencyActive = emergencyActive;
        this.pedestrianActive = pedestrianActive;
        this.remainingTime = remainingTime;
    }

    public TrafficState getCurrentState() {
        return currentState;
    }

    public TrafficSignal getRoadA() {
        return roadA;
    }

    public TrafficSignal getRoadB() {
        return roadB;
    }

    public boolean isEmergencyActive() {
        return emergencyActive;
    }

    public boolean isPedestrianActive() {
        return pedestrianActive;
    }

    public int getRemainingTime() {
        return remainingTime;
    }
}
