
package examenparcial3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.awt.BasicStroke;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;
import javax.swing.JFrame;

public class ExamenParcial3 extends JPanel{

  
    
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

   Graphics2D g2d = (Graphics2D) g;
   
   g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   
   g2d.setColor(new Color(240,240,240));
   g2d.fillRect(0, 0, getWidth(), getHeight());
   
   g2d.setColor(Color.decode("#FF0000"));
   g2d.setStroke(new BasicStroke(3));
   g2d.drawLine(50, 50, 450, 450);
   
   g2d.setColor(new Color(0, 102, 204));
   g2d.fillRect(100, 150, 120, 80);
   
   AffineTransform estadoOriginal = g2d.getTransform();
   
   g2d.translate(150, 150);
   g2d.setColor(Color.BLACK);
   g2d.setStroke(new BasicStroke(1));
   g2d.drawRect(100, 150, 120, 80);
   
   g2d.setTransform(estadoOriginal);
   
   g2d.setColor(Color.BLACK);
   g2d.setFont(new Font( "Arial", Font.BOLD, 16));
   g2d.drawString("MATRICULA: 24ISICM005", 20, 480);
       
    }

    public static void main(String[] args) {
      
      JFrame ventana = new JFrame("examen 3:rectangulo");
      ExamenParcial3 lienzo = new ExamenParcial3();
      
      ventana.add(lienzo);
      ventana.setSize(516, 539);
      ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      ventana.setLocationRelativeTo(null);
      ventana.setVisible(true);  
   
        
    }


    
    }

