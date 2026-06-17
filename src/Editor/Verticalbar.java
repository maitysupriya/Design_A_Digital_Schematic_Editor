/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Editor;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Verticalbar extends JPanel {

	 
	 JButton track;
    JButton component;
    JButton select;
    JButton bus;
    JButton junction;
    JButton noc;
    Color activeColor = Color.lightGray;
    Color inactiveColor = new Color(238,238,238);
    static Verticalbar instance;

    public Verticalbar() {
        instance = this;
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        JToolBar selectBar = new JToolBar(JToolBar.VERTICAL);
        selectBar.setBorder(BorderFactory.createLineBorder(Color.red));
        
        bus = new JButton(Images.bus);
        bus.setToolTipText("Bus");
        junction = new JButton(Images.junction);
        junction.setToolTipText("Junction");
        noc = new JButton(Images.noc);
        noc.setToolTipText("NO Connection Flag");

        select = new JButton(Images.delete);
        select.setToolTipText("Delete Obeject");
        component = new JButton(Images.com);
        component.setToolTipText("Component Mode");
        track = new JButton(Images.w);
        track.setToolTipText("Place wire");
        JButton text = new JButton(Images.text);
        text.setToolTipText("Text");

        select.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	Mouse.mode = Mouse.Mode.Select;
                setActive(e);              
            }

        });
        component.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Mouse.mode = Mouse.Mode.Component;
                setActive(e);
            }
        });


        track.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Mouse.mode = Mouse.Mode.Track;
                setActive(e);
            }
        });


        selectBar.add(track);selectBar.add(bus);selectBar.add(component);selectBar.add(select);                
         selectBar.add(junction);selectBar.add(noc);selectBar.add(text);
        selectBar.setFloatable(false);

        this.add(selectBar);
        this.add(new ComponentsViewer());
        this.setBorder(BorderFactory.createLineBorder(Color.green));

    }

    void setActive(ActionEvent e) {
        select.setBackground(inactiveColor);
        component.setBackground(inactiveColor);
        track.setBackground(inactiveColor);
        ((JButton) e.getSource()).setBackground(activeColor);
    }
    
   void setComponentActive(){
        select.setBackground(inactiveColor);
        component.setBackground(activeColor);
        track.setBackground(inactiveColor);
    }
}
