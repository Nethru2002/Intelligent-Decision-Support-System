package lk.nibm.idss.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ComponentEventListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("GUI Component Event Triggered: " + e.getActionCommand());
    }
}