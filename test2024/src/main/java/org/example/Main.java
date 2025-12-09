package org.example;




import javax.swing.*;

public class Main {

    public static void main(String[] args) {


        ServiceManager manager = new ServiceManager();


        GUIgrid gui = new GUIgrid(manager);


        new Thread(() -> {
            while (true) {


                MedicalNotification notification = HospitalInformation.getMedicalNotificationFromDoctor();
                manager.handleDoctorNotification(notification);


                manager.tickHour();


                SwingUtilities.invokeLater(gui::updateGrid);

                if (HospitalInformation.getHourCount() % 24 == 0) {
                    manager.printDailyReport();
                }


                HospitalInformation.waitAnHour();
            }
        }).start();


        SwingUtilities.invokeLater(() -> gui.getFrame().setVisible(true));
    }
}




        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.



