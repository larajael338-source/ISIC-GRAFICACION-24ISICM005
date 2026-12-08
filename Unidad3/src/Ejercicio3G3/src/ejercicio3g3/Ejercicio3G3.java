
package ejercicio3g3;
import javax.swing.*;
import java.awt.*;

public class Ejercicio3G3 extends JPanel {
    int[] xOrig = {200, 320, 320, 200};
    int[] yOrig = {180, 180, 210, 210};
    int xp = 200, yp = 195; // Punto pivote
    double anguloGrados = 145.0;  //CAMBIO 1

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Original
        g.setColor(Color.green); //CAMBIO 2
        g.drawPolygon(xOrig, yOrig, 4); 

        // Rotación manual usando Math.toRadians
        double rad = Math.toRadians(anguloGrados);
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        int[] xRot = new int[4];
        int[] yRot = new int[4];

        for (int i = 0; i < 4; i++) {
            int dx = xOrig[i] - xp;
            int dy = yOrig[i] - yp;
            xRot[i] = (int) Math.round(xp + (dx * cos - dy * sin));
            yRot[i] = (int) Math.round(yp + (dx * sin + dy * cos));
        }

        g.setColor(new Color(130, 26, 214));
        g.fillPolygon(xRot, yRot, 4);

        // Dibujar pivote
        g.setColor(Color.RED);
        g.fillOval(xp - 4, yp - 4, 8, 8);
        g.drawString("Pivote (" + xp + "," + yp + ") | Rotación: 45°", 20, 30); 
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Rotación - Nivel Básico");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio3G3());
        frame.setSize(450, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
        
    
    

