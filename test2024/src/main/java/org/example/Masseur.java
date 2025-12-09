package org.example;

public class Masseur extends Service{
    public Masseur(String startingBay){
        super("Masseur",startingBay);
    }


    @Override
    public int getActionDuration() {
        return 2; // Dialysis takes 4 hours
    }
}
