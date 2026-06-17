/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Editor;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    static Sheet sheet;
    static SimulateToolbar sim;
    static String fixedTitle = "Designer Page";
    static String fileName = "Untitled";
    static String title = fileName+" - "+fixedTitle;
    static Window ref;
    public Window(){
    	Image icon=Toolkit.getDefaultToolkit().getImage("Images\\wer.png");
    	setIconImage(icon);
        ref = this;
        this.setTitle(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.setSize(new Dimension(1800, 1000));
        this.setJMenuBar(new MenuBar());
        this.add(new Toolbar(), BorderLayout.NORTH);
        this.add(new Verticalbar(), BorderLayout.WEST);
        sheet = new Sheet(3000,2000);
        JScrollPane thePane = new JScrollPane(sheet);
        this.add(thePane, BorderLayout.CENTER);
        sim = new SimulateToolbar();
        this.add(sim, BorderLayout.SOUTH);        
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    
    static void changeTitle(String s){
        title = s+" - "+fixedTitle;
        ref.setTitle(title);
    }
}
