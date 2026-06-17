package Editor;
import javax.swing.*;
import javax.xml.*;

import java.awt.*;
import java.awt.Component;
import java.awt.event.*;
import java.io.*;
import java.text.Format;

public class PCBMainPage extends JFrame implements ActionListener {
	
	 public static Frame win = null;

	 //public static final String xmlFilePath = "C:\\Users\\nikos7\\Desktop\\files\\xmlfile.xml";
	  public static int toolMode = 0;

		Component comp=null;
	JMenu file, view, tools, browse, performance, help;  
    JMenuItem i1, i2, i3, i4, i5, i6, b1, b2, b3;  
    JMenuBar mb;   
	JFrame f =new JFrame();
	 JTextArea textArea=new JTextArea();
	// JtextArea.setHighlighter=null;
	PCBMainPage() {
		
	//Creating Main Frame
    JFrame f =new JFrame();
	Image icon=Toolkit.getDefaultToolkit().getImage("Images\\wer.png");
	f.setIconImage(icon);
	f.setLayout(null);
	f.setBounds(200, 100, 1500, 900);
	f.setVisible(true);
	f.setTitle("PCBCad ");
	f.setDefaultCloseOperation(EXIT_ON_CLOSE);
	
	
	// Creating Filemenu...
	 mb=new JMenuBar();  
    file=new JMenu("File");  
    file.setMnemonic(KeyEvent.VK_F);   
    ImageIcon qs2 = new ImageIcon("Images\\new1.png");
    i1=new JMenuItem("New", qs2);  
    i1.addActionListener(this);   
   ImageIcon qs1 = new ImageIcon("Images\\openicon.png");
    i2=new JMenuItem("Open",qs1); 
    i2.addActionListener(this);    
    ImageIcon qs = new ImageIcon("Images\\exit.png");
    i3=new JMenuItem("Exit",qs);
    i3.addActionListener(this);

    file.add(i1); file.add(i2); file.add(i3);   
    mb.add(file); 
   
    view=new JMenu("View"); 
    view.setMnemonic(KeyEvent.VK_V); 
    i6=new JMenuItem("Refress");  
    view.add(i6);
    mb.add(view);
   
    browse=new JMenu("Browse");
    browse.setMnemonic(KeyEvent.VK_B); 
    b1=new JMenuItem("Open Text Editor"); 
    b2=new JMenuItem("Open Local File.."); 
    b3=new JMenuItem("Browse Project Files"); 
    browse.add(b1);browse.add(b2);browse.add(b3);
    mb.add(browse);
 
    help=new JMenu("Help"); 
    help.setMnemonic(KeyEvent.VK_H); 
    mb.add(help);
    f.setJMenuBar(mb);
    textArea.setSize(1850,1000);
    textArea.setFont(new Font("Monospaced", Font.BOLD, 20));
    f.add(textArea);   
	}
    
    public void actionPerformed(ActionEvent ae)
	{
    	if(ae.getSource() == i1) 
		{
			this.setVisible(false); 			
			 CircuitSimulator.getCategories();
		        win = new Window();			
			new Window().setVisible(true);
			System.out.println("Project Opened.");
		}
    	else if(ae.getSource() == i2)
    		{
       		JFileChooser fileChooser = new JFileChooser();    	
			fileChooser.setCurrentDirectory(new File(".")); // select file to open			
			int response= fileChooser.showOpenDialog(null);  
			if(response == JFileChooser.APPROVE_OPTION)
			{
				File file = new File(fileChooser.getSelectedFile().getAbsolutePath());
				System.out.println(file);
			}    		
    	}
    	else if(ae.getSource() == i3) 
		{
    		System.exit(0);
		}	
	}
	
		public static void main(String[] args) {
		// TODO Auto-generated method stub
			new PCBMainPage();
	}

}
