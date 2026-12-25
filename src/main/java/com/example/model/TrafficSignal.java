
package com.example.model;

public class TrafficSignal {

    private boolean red;
    private boolean yellow;
    private boolean green;

    public TrafficSignal(boolean red, boolean yellow, boolean green) {
        this.red = red;
        this.yellow = yellow;
        this.green = green;
    }

    public boolean isRed() {
        return red;
    }

    public boolean isYellow() {
        return yellow;
    }

    public boolean isGreen() {
        return green;
    }
}
