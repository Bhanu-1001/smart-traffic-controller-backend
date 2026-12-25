
package com.example.service;

import org.springframework.stereotype.Service;
import com.example.model.TrafficState;
import com.example.model.TrafficSignal;
import com.example.model.TrafficStatus;

@Service
public class TrafficControllerService {

    private TrafficState currentState = TrafficState.A_GREEN;

    private int greenTime = 10;
    private int yellowTime = 3;
    private int allRedTime = 2;
    private int pedestrianTime = 5;

    private int remainingTime = greenTime;

    private boolean emergencyActive = false;
    private boolean emergencyReleasePending = false;
    private boolean pedestrianPending = false;

    private TrafficState pedestrianResumeState =
            TrafficState.A_GREEN;

    // Emergency override
    public synchronized void setEmergencyOverride(boolean active) {

        emergencyActive = active;

        if (active) {
            currentState = TrafficState.EMERGENCY;
            emergencyReleasePending = false;
            remainingTime = 0;
        } else if (currentState == TrafficState.EMERGENCY) {
            emergencyReleasePending = true;
            remainingTime = allRedTime;
        }
    }

    // Pedestrian request
    public synchronized void requestPedestrianCrossing() {

    if (!emergencyActive &&
        currentState != TrafficState.EMERGENCY &&
        currentState != TrafficState.PEDESTRIAN) {

        pedestrianPending = true;
        System.out.println("PEDESTRIAN REQUEST RECEIVED");
    }
}

    // Advance FSM by one second
    public synchronized void advanceOneSecond() {

        // Emergency handling
        if (currentState == TrafficState.EMERGENCY) {

            if (emergencyActive) {
                return;
            }

            if (emergencyReleasePending) {
                remainingTime--;

                if (remainingTime <= 0) {

                    emergencyReleasePending = false;

                    if (pedestrianPending) {
                        enterPedestrian(TrafficState.B_GREEN);
                    } else {
                        changeState(
                                TrafficState.B_GREEN,
                                greenTime
                        );
                    }
                }
            }

            return;
        }

        remainingTime--;

        if (remainingTime > 0) {
            return;
        }

        // Normal traffic FSM
        switch (currentState) {

            case A_GREEN:
                changeState(
                        TrafficState.A_YELLOW,
                        yellowTime
                );
                break;

            case A_YELLOW:
                changeState(
                        TrafficState.ALL_RED_1,
                        allRedTime
                );
                break;

            case ALL_RED_1:
                System.out.println("REACHED ALL_RED_1, pending = " + pedestrianPending);

                if (pedestrianPending) {
                    enterPedestrian(TrafficState.B_GREEN);
                } else {
                    changeState(
                            TrafficState.B_GREEN,
                            greenTime
                    );
                }
                break;

            case B_GREEN:
                changeState(
                        TrafficState.B_YELLOW,
                        yellowTime
                );
                break;

            case B_YELLOW:
                changeState(
                        TrafficState.ALL_RED_2,
                        allRedTime
                );
                break;

            case ALL_RED_2:
                System.out.println("REACHED ALL_RED_2, pending = " + pedestrianPending);

                if (pedestrianPending) {
                    enterPedestrian(TrafficState.A_GREEN);
                } else {
                    changeState(
                            TrafficState.A_GREEN,
                            greenTime
                    );
                }
                break;

            case PEDESTRIAN:
    System.out.println("PEDESTRIAN MODE COMPLETED");

    changeState(
            pedestrianResumeState,
            greenTime
    );
    break;
        }
    }

    // Change current state
    private void changeState(
            TrafficState state,
            int duration) {

        currentState = state;
        remainingTime = duration;
    }

    // Pedestrian crossing mode
    private void enterPedestrian(
            TrafficState resumeState) {
                System.out.println("ENTERING PEDESTRIAN MODE, resume = " + resumeState);

        pedestrianResumeState = resumeState;
        pedestrianPending = false;

        changeState(
                TrafficState.PEDESTRIAN,
                pedestrianTime
        );
    }

    // Generate traffic signal outputs
    public synchronized TrafficStatus getStatus() {

        TrafficSignal roadA;
        TrafficSignal roadB;

        switch (currentState) {

            case A_GREEN:
                roadA = new TrafficSignal(false, false, true);
                roadB = new TrafficSignal(true, false, false);
                break;

            case A_YELLOW:
                roadA = new TrafficSignal(false, true, false);
                roadB = new TrafficSignal(true, false, false);
                break;

            case B_GREEN:
                roadA = new TrafficSignal(true, false, false);
                roadB = new TrafficSignal(false, false, true);
                break;

            case B_YELLOW:
                roadA = new TrafficSignal(true, false, false);
                roadB = new TrafficSignal(false, true, false);
                break;

            default:
                roadA = new TrafficSignal(true, false, false);
                roadB = new TrafficSignal(true, false, false);
                break;
        }

        return new TrafficStatus(
                currentState,
                roadA,
                roadB,
                emergencyActive,
                currentState == TrafficState.PEDESTRIAN,
                remainingTime
        );
    }
}
