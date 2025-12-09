package org.example;




import javax.swing.*;
import java.awt.*;
import java.util.*;

public class GUIgrid {

    private JFrame frame;
    private Map<String, JLabel> bayLabels;
    private ServiceManager manager;

    // 8 个病房名字
    private final String[] bayNames = {
            "Nightingale", "Barton", "Seacole", "Dix",
            "Henderson", "Cavell", "Breckinridge", "Sanger"
    };

    public GUIgrid(ServiceManager manager) {
        this.manager = manager;
        bayLabels = new HashMap<>();

        // create JFrame
        frame = new JFrame("ICU Ward Services");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 450);
        frame.setLayout(new GridLayout(2, 4, 5, 5)); // 2 行 4 列，5px 间距

        // initialise JLabel for each bay
        for (String bay : bayNames) {
            JLabel label = new JLabel();
            label.setVerticalAlignment(JLabel.TOP);
            label.setFont(new Font("Arial", Font.PLAIN, 14));
            label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            bayLabels.put(bay, label);
            frame.add(label);
        }

        frame.setVisible(true);
        updateGrid();
    }

    // refresh
    public void updateGrid() {
        for (String bay : bayNames) {
            StringBuilder sb = new StringBuilder();
            sb.append("<html><b>").append(bay).append("</b><br>");


            for (Service s : manager.getAllServices()) {
                if (s.getCurrentBay().equals(bay)) {
                    sb.append(s.getName())
                            .append(": ")
                            .append(s.getStatusText())
                            .append("<br>");
                }
            }

            sb.append("</html>");
            bayLabels.get(bay).setText(sb.toString());
        }
    }


    public JFrame getFrame() {
        return frame;
    }
}

