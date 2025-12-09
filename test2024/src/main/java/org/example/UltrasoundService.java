package org.example;

public class UltrasoundService extends Service {

    public UltrasoundService(String startingBay) {
        super("Ultrasound", startingBay);
    }

    @Override
    public int getActionDuration() {
        return 3; // Ultrasound takes 3 hours
    }
}
