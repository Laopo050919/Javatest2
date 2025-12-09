package org.example;

public class ECGService extends Service {

    public ECGService(String startingBay) {
        super("ECG", startingBay);
    }

    @Override
    public int getActionDuration() {
        return 1; // ECG takes 1 hour
    }
}

