/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Editor;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
public class SimulateToolbar extends JToolBar {

    JButton mousePos;
    //JButton message;
    static SimulateToolbar ref;
    static boolean running = false;
    static Color inactiveColor = new Color(238,238,238);

    public SimulateToolbar() {
        ref = this;
        this.setLayout(new BorderLayout());


        mousePos = new JButton("Mouse Pos");
        mousePos.setEnabled(false);
        mousePos.setPreferredSize(new Dimension(150, 10));
       // message = new JButton("Messages!!!");
       // message.setEnabled(false);
       // add(message, BorderLayout.CENTER);
        add(mousePos, BorderLayout.LINE_END);

        this.setFloatable(true);

    }

    public void changeMousePosition(int x, int y) {

        mousePos.setText("X: " + x + " | Y: " + y);
    }

    public static void warningMessage() {
        Thread t = new Thread() {
            public void run() {
                running = true;
                //ref.message.setText("SHORT!!!!!!!!!!");
               // ref.message.setBackground(Color.red);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ex) {
                    Logger.getLogger(SimulateToolbar.class.getName()).log(Level.SEVERE, null, ex);
                }
                //ref.message.setText("No Messages!!!");
              //  ref.message.setBackground(inactiveColor);
                running = false;
            }
        };
        t.start();
    }
}
