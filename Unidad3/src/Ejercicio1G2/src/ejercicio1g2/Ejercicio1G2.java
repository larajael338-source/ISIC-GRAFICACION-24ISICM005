package Ejercicio1g2;
import javax.swing.*;
import java.awt.*;

public class Ejercicio1G2 extends JPanel {
    // Coordenadas originales del triángulo
    int[] xOrig = {20, 500, 250};   //cambio 1
    int[] yOrig = {150, 50, 150};
    
    // Vector de traslación
    int tx = 80;    //cambio 2
    int ty = 100;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // 1. Dibujar figura original
        g.setColor(Color.GREEN); 
        g.fillPolygon(xOrig, yOrig, 2);
        g.setColor(Color.BLACK);
        g.drawString("Original", xOrig[0], yOrig[0] + 10);

        // 2. Calcular nuevos vértices manualmente
        int[] xTras = new int[3];
        int[] yTras = new int[3];
        for (int i = 0; i < 3; i++) {
            xTras[i] = xOrig[i] + tx;
            yTras[i] = yOrig[i] + ty;
        }

        // 3. Dibujar figura trasladada
        g.setColor(new Color(182, 113, 143)); //cambio 3
        g.fillPolygon(xTras, yTras, 3);
        g.drawString("Trasladada (" + tx + ", " + ty + ")", xTras[0], yTras[0] + 15);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Traslación - Nivel Básico");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio1G2());
        frame.setSize(450, 350);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}