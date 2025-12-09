package org.example;

public abstract class Service {
    protected String name;
    protected String currentBay;
    protected boolean active = false;
    protected int remainingHours = 0;

    public Service(String name, String startingBay) {
        this.name = name;
        this.currentBay = startingBay;
    }

    public abstract int getActionDuration();   // 多态（不同服务不同时间）

    public boolean isActive() {
        return active;
    }

    public String getName() {
        return name;
    }
    public void moveToBay(String bay) {
        if (active) {
            System.out.println(name + " is currently active! Cannot move.");
            return;
        }
        HospitalInformation.requestPorter(bay, name);
        this.currentBay = bay;
        this.remainingHours = getActionDuration();
        this.active = true;
    }

    public String getCurrentBay() {
        return currentBay;
    }

    public String getStatusText() {
        if (active && remainingHours > 0) {
            return "Active (" + remainingHours + "h remaining)";
        } else if (!active && remainingHours == 0) {
            return "Inactive";
        } else {
            // 理论上不会到这里，如果出现说明状态异常
            return "Error: Invalid State";
        }
    }



    public void tickHour() {

        // service not run
        if (!active) {
            remainingHours = 0;  // 强制一致
            return;
        }

        // safe consideration
        if (remainingHours > 0) {
            remainingHours--;
        }

        // task complete
        if (remainingHours <= 0) {
            remainingHours = 0;
            active = false;
        }
    }
}




