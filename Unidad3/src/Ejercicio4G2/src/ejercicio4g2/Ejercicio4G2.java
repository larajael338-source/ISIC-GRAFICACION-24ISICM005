
package ejercicio4g2;

import javax.swing.*;
import java.awt.*;

public class Ejercicio4G2 extends JPanel {
    int[] xOrig = {300, 400, 200, 300};   //CAMBIO 1
    int[] yOrig = {200, 500, 100, 100};   //CAMBIO 2
    double shx = 1.7; // Factor de sesgado en X     //CAMBIO 3

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Original
        g.setColor(Color.GREEN);
        g.fillPolygon(xOrig, yOrig, 4);

        // Sesgado respecto a la base y = 200
        int yRef = 200;
        int[] xShear = new int[4];
        int[] yShear = new int[4];

        for (int i = 0; i < 4; i++) {
            // Desplazamiento proporcional a la altura respecto a yRef
            xShear[i] = (int) (xOrig[i] + shx * (yRef - yOrig[i]));
            yShear[i] = yOrig[i];
        }

        g.setColor(new Color(226, 18, 156, 80));  //CAMBIO 4 
        g.fillPolygon(xShear, yShear, 4);
        g.setColor(Color.BLACK);
        g.drawPolygon(xShear, yShear, 4);
        g.drawString("Sesgado Horizontal (shx = " + shx + ")", 100, 85);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sesgado - Nivel Básico");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio4G2());
        frame.setSize(450, 320);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
        
    
    

