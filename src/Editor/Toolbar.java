/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Editor;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class Toolbar extends JToolBar{
    private static final Action Seperator = null;
    public Sheet panel;


	public Toolbar(){                                    
         JButton _new = new JButton(Images._new);
         _new.setToolTipText("New File");
         JButton grid = new JButton(Images.grid);        
         grid.setToolTipText("Page Setup");
         JButton saveall = new JButton(Images.saveall);
         saveall.setToolTipText("Save All");
         JButton foot = new JButton(Images.foot);
         foot.setToolTipText("Foot");
         JButton hide = new JButton(Images.hide);
         hide.setToolTipText("Hide Grid");
         hide.setSelected(true);
         hide.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 CircuitSimulator.win.sheet.toggleGrid();
                 CircuitSimulator.win.sheet.repaint();
             }
         });
         JButton print = new JButton(Images.print);
         print.setToolTipText("Print Sheet");
         print.addActionListener(new ActionListener() {
             public void actionPerformed(ActionEvent event) {
                 try {
					new Print();
				} catch (Exception e) {					
				}
             }
         });
         JButton  rules= new JButton(Images.rules);
         rules.setToolTipText("Rules");
         JButton  undo= new JButton(Images.undo);
         undo.setToolTipText("Undo");
         JButton  redo1= new JButton(Images.redo);
         redo1.setToolTipText("Redo");                
         JButton open = new JButton(Images.open);
         open.setToolTipText("Open Design");
         JButton save = new JButton(Images.save);
         save.setToolTipText("Save Design");
                  
         this.add(_new);this.add(grid);this.add(saveall);this.add(foot);this.add(hide);this.add(print);
         this.add(rules);this.add(undo);this.add(redo1);this.add(open);this.add(save);        
         this.setFloatable(false);
    }   
}
