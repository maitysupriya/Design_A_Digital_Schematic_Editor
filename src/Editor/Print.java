package Editor;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.print.Book;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

public class Print extends JFrame {

JFrame f= new JFrame();
private final static int POINTS_PER_INCH = 72;
 
  public Print()throws Exception
  {
	  	  BufferedImage bufferedImage = null;
		 
	   Robot robot = new Robot();
	 
	    // Capture a particular area on the screen
	 
	    int x = 230;
	 
	    int y = 92;
	 
	    int width = 1800;
	 
	    int height = 890;
	 
	    Rectangle area = new Rectangle(x, y, width, height);
	 
	    bufferedImage = robot.createScreenCapture(area);

	 
	  File file = new File("screenshot_small.png");
	 
	
	ImageIO.write(bufferedImage, "png", file);
	  f.setSize(400, 600);
	  f.setDefaultCloseOperation(EXIT_ON_CLOSE);

    PrinterJob printJob = PrinterJob.getPrinterJob();

    Book book = new Book();

    //book.append(new IntroPage(), printJob.defaultPage());

    PageFormat documentPageFormat = new PageFormat();
    documentPageFormat.setOrientation(PageFormat.LANDSCAPE);
    book.append(new Document(), documentPageFormat);

 
    book.append(new Document(), documentPageFormat);

    printJob.setPageable(book);

    if (printJob.printDialog()) {
        printJob.print();
    }
}
}
  


 



 

