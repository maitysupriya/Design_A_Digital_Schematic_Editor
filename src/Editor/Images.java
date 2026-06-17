/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Editor;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Images {
	
	 static ImageIcon bus = new ImageIcon("Images\\bus.png");
	 static ImageIcon com= new ImageIcon("Images\\com.png");
	 static ImageIcon delete = new ImageIcon("Images\\delete.png");
     static ImageIcon w = new ImageIcon("Images\\wire.png");
	 static ImageIcon junction = new ImageIcon("Images\\junction.png");
	 static ImageIcon noc = new ImageIcon("Images\\noconnectionflag.png");
	 static ImageIcon text = new ImageIcon("Images\\Text.png");
	 static ImageIcon grid = new ImageIcon("Images\\gridsize.png");
	 static ImageIcon saveall = new ImageIcon("Images\\saveall.png");
	 static ImageIcon foot = new ImageIcon("Images\\footprinteditor.png");
	 static ImageIcon hide = new ImageIcon("Images\\hideGrid.png");
	 static ImageIcon print = new ImageIcon("Images\\print.png");
	 static ImageIcon rules = new ImageIcon("Images\\Perform Electirc Rules check.png");
	 static ImageIcon redo = new ImageIcon("Images\\redo.png");
	 static ImageIcon undo = new ImageIcon("Images\\undo.png");
	
        static ImageIcon exit = new ImageIcon("Images\\menubar\\quit.png");
        static ImageIcon close = new ImageIcon("Images\\menubar\\close.png");
        static ImageIcon exitSmall = getScaledImageIcon(exit, 15, 15);
        static ImageIcon _new = new ImageIcon("Images\\\\menubar\\new.png");
        static ImageIcon open = new ImageIcon("Images\\menubar\\open.png");
        static ImageIcon save = new ImageIcon("Images\\menubar\\save.png");
        
        static ImageIcon play = new ImageIcon("Images\\sim\\play.png");
        static ImageIcon pause = new ImageIcon("Images\\sim\\pause.png");
        static ImageIcon stop = new ImageIcon("Images\\sim\\stop.png");
        
//        static ImageIcon IC = new ImageIcon("images/ic.png");
       // static ImageIcon IC = getScaledImageIcon(new ImageIcon("Images\\ICs\\ic2.png"), 150, 150);
   
        
    private static ImageIcon getScaledImageIcon(ImageIcon srcIcon, float _w, float _h) {
        float y = srcIcon.getIconHeight();
        float x = srcIcon.getIconWidth();
        
        float zoomX = _w/x;
        float zoomY = _h/y;
        float zoom;
        if(zoomX>zoomY)
            zoom = zoomY;
        else zoom = zoomX;
        
        int w = (int) (zoom * x);
        int h = (int) (zoom * y);
        
        Image srcImg = srcIcon.getImage();

        BufferedImage resizedImg = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = resizedImg.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(srcImg, 0, 0, w, h,Color.WHITE, null);
        g2.dispose();
        return new ImageIcon(resizedImg);
    }

    private static Image getScaledImage(Image srcImg, int w, int h) {
        BufferedImage resizedImg = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = resizedImg.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(srcImg, 0, 0, w, h, null);
        g2.dispose();
        return resizedImg;
    }
}
