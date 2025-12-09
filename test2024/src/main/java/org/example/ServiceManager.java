package org.example;


import java.util.*;

public class ServiceManager {

    private List<Service> services = new ArrayList<>();
    private Queue<MedicalNotification> pendingNotifications = new LinkedList<>();

    //
    public ServiceManager() {
        services.add(new UltrasoundService("Nightingale"));
        services.add(new ECGService("Seacole"));
        services.add(new DialysisService("Henderson"));
        services.add(new Masseur("Seacole")); // 假设 Masseur 是 MassageService 子类
    }

    //
    public List<Service> getAllServices() {
        return services;
    }

    //handle
    public void handleDoctorNotification(MedicalNotification notification) {
        if (notification.getService().equals("None")) return;

        //
        Service s = findServiceByName(notification.getService());

        if (s == null) return;

        if (!s.isActive()) {
            s.moveToBay(notification.getBay());
        }
        else {

            pendingNotifications.add(notification);
        }
    }


    public void tickHour() {

        for (Service s : services) {
            boolean wasActive = s.isActive();
            s.tickHour();


            if (wasActive && !s.isActive()) {
                Iterator<MedicalNotification> it = pendingNotifications.iterator();
                while (it.hasNext()) {
                    MedicalNotification n = it.next();
                    if (n.getService().equals(s.getName())) {
                        s.moveToBay(n.getBay());
                        it.remove();
                        break;
                    }
                }
            }
        }
    }


    private Service findFreeService(String serviceName) {
        for (Service s : services) {
            if (!s.isActive() && s.getName().equals(serviceName)) {
                return s;
            }
        }
        return null;
    }


    private Service findServiceByName(String serviceName) {
        for (Service s : services) {
            if (s.getName().equals(serviceName))
                return s;
        }
        return null;
    }


    public void printDailyReport() {
        System.out.println("---- 24-hour Status Report ----");
        for (Service s : services) {
            System.out.println(s.getName() + " in " + s.getCurrentBay()
                    + " | " + s.getStatusText());
        }
        System.out.println("--------------------------------");
    }


    public void runSimulation(int totalHours) {
        for (int h = 0; h < totalHours; h++) {
            System.out.println("Hour: " + HospitalInformation.getHourCount());

            MedicalNotification notification = HospitalInformation.getMedicalNotificationFromDoctor();
            handleDoctorNotification(notification);

            tickHour();

            if (HospitalInformation.getHourCount() % 24 == 0) {
                printDailyReport();
            }

            HospitalInformation.waitAnHour();
        }
    }
}
