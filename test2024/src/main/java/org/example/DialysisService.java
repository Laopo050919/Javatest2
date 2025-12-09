package org.example;

public class DialysisService extends Service {

    public DialysisService(String startingBay) {
        super("Dialysis", startingBay);
    }

    @Override
    public int getActionDuration() {
        return 4; // Dialysis takes 4 hours
    }
}

