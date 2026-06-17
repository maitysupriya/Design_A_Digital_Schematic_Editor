/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Editor;

import javax.swing.*;
import java.awt.event.*;

public class MenuBar extends JMenuBar implements ActionListener{

	private static final long serialVersionUID = 1L;

	public MenuBar() {
    	JMenu  edit, view, run, tools;
        JMenuItem e1, e2, e3, e4, e5, e6, e7, e8;
        JMenuItem v4, v5,v6,v8 , v10;
        JMenuItem p1, p2, p3, p4, p7, p8;
        JMenuItem i1, i2;
    	
    	
		// Creating Menubar	
		// Creating Edit Menu...
				edit = new JMenu("Edit");
				edit.setMnemonic(KeyEvent.VK_E);
				e1 = new JMenuItem("Undo");
				e1.addActionListener(this);
				e2 = new JMenuItem("Redo");
				e2.addActionListener(this);
				e3 = new JMenuItem("Cut");
				e3.addActionListener(this);
				e4 = new JMenuItem("Coppy");
				e4.addActionListener(this);
				e5 = new JMenuItem("Paste");
				e5.addActionListener(this);
				e6 = new JMenuItem("Delete");
				e6.addActionListener(this);
				e7 = new JMenuItem("Find");
				e7.addActionListener(this);			
				e8 = new JMenuItem("Page Setting");
				edit.add(e1);edit.add(e2);edit.add(e3);edit.add(e4);edit.add(e5);edit.add(e6);edit.add(e7);edit.add(e8);
				
				// Creating View Menu...
				view = new JMenu("View");
				view.setMnemonic(KeyEvent.VK_V);
				v4 = new JMenuItem("Zoom In");
				v5 = new JMenuItem("Zoom Out");
				v6 = new JMenuItem("Zoom To Fit");
				v8 = new JMenuItem("Grid");
				JCheckBoxMenuItem grid = new JCheckBoxMenuItem("Show Grid");
		        grid.setState(true);
		        grid.addActionListener(new ActionListener() {
		            public void actionPerformed(ActionEvent event) {
		                CircuitSimulator.win.sheet.toggleGrid();
		                CircuitSimulator.win.sheet.repaint();
		            }
		        });
				v10  = new JMenuItem("Vieew Hidden Pins");
				view.add(v4);view.add(v5);view.add(v6);view.add(v8);view.add(grid);view.add(v10);
				
				// Creating Tools Menu...
				tools= new JMenu("Tools");	
				tools.setMnemonic(KeyEvent.VK_T);
				p1 = new JMenuItem("Symbol");
				p1.addActionListener(this);
				p2 = new JMenuItem("Power Point");
				p2.addActionListener(this);
				p3 = new JMenuItem("Wire");
				p3.addActionListener(this);
				p4 = new JMenuItem("Bus");
				p4.addActionListener(this);
				p7 = new JMenuItem("No Connection Falg");
			    p7.addActionListener(this);
				p8 = new JMenuItem("Junction");
				p8.addActionListener(this);
				tools.add(p1);tools.add(p2);tools.add(p3);tools.add(p4);tools.add(p7);tools.add(p8);
	
				
				// Creating Inspect Menu...
				run = new JMenu("Run");
				run.setMnemonic(KeyEvent.VK_R);
				i1= new JMenuItem("Run Schematic Diagram");
				run.add(i1);
				i2= new JMenuItem("Simulator");
				run.add(i2);  	
    	
        JMenu file = new JMenu("File");
        file.setMnemonic(KeyEvent.VK_F);
        JMenuItem _new = new JMenuItem("New");
        _new.setMnemonic(KeyEvent.VK_N);
               _new.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                Component.drawable.clear();
                Wire.allTheWires.clear();
                Node.allTheNodes.clear();
                Window.ref.changeTitle("Untitled");
            }
        });
              JMenuItem f7 = new JMenuItem("Print");
              
        JMenuItem open = new JMenuItem("Open");
        open.setMnemonic(KeyEvent.VK_O);
        open.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                new FileChooserDialog(FileChooserDialog.SaveORLoad.Load);
            }
        });
        JMenuItem save = new JMenuItem("Save");
        save.setMnemonic(KeyEvent.VK_S);
        save.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                new FileChooserDialog(FileChooserDialog.SaveORLoad.Save);
            }
        });
        JMenuItem saveAs = new JMenuItem("Save As  ");
        saveAs.setMnemonic(KeyEvent.VK_A);
        saveAs.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                new FileChooserDialog(FileChooserDialog.SaveORLoad.Save);
            }
        });
        JMenuItem exit = new JMenuItem("Exit", Images.close);
        exit.setMnemonic(KeyEvent.VK_X);
        exit.setToolTipText("Exit application");
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                System.exit(0);
            }
        });
        file.add(_new);
        file.add(open);
        file.add(f7);
        file.addSeparator();
        file.add(save);
        file.add(saveAs);
        file.addSeparator();
        file.add(exit);

        JMenu help = new JMenu("Help");
        help.setMnemonic(KeyEvent.VK_H);
        JMenuItem about = new JMenuItem("About");
        JMenuItem helpItem = new JMenuItem("Help");
        help.add(helpItem);
        help.addSeparator();
        help.add(about);
        about.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent event) {
                System.out.println("About");
                JOptionPane.showMessageDialog(null, "Process Control Board Designed by: \n    Supriya Maity, Sourav Sau \n    2022",
                        "Designer Page", JOptionPane.PLAIN_MESSAGE);
            }
        });
        this.add(file);
        this.add(edit);		
        this.add(view);
		this.add(tools);
		this.add(run);
        this.add(help);
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}
}
