
package ejercicio6g2;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

public class Ejercicio6G2 extends JFrame {
    private double sx = 1.0, sy = 1.0;

    public Ejercicio6G2() {
        setTitle("2.1.2 Escalamiento No Uniforme Anclado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());

        JPanel lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int cx = getWidth() / 2;
                int cy = getHeight() / 2;

                // Ejes de referencia
                g2d.setColor(Color.MAGENTA);  //CAMBIO 1    //CAMBIO EL COLOR DE LAS LINEAS DONDE VAN LOS EJES
                g2d.drawLine(cx, 0, cx, getHeight());
                g2d.drawLine(0, cy, getWidth(), cy);

                // Figura base centrada en (0,0) local
                RoundRectangle2D rect = new RoundRectangle2D.Double(-50, -50, 100, 100, 20, 20);

                // Transformación compuesta: Trasladar al centro -> Escalar
                AffineTransform at = new AffineTransform();
                at.translate(cx, cy);
                at.scale(sx, sy);

                g2d.setColor(new Color(12, 168, 170, 180));   //CAMBIO 2   //CAMBIO EL COLOR DE LA FIGURA
                g2d.fill(at.createTransformedShape(rect));
                g2d.setColor(Color.BLACK);
                g2d.draw(at.createTransformedShape(rect));
            }
        };

        JPanel controles = new JPanel(new GridLayout(2, 2));
        JSlider sliderX = new JSlider(20, 300, 100);
        JSlider sliderY = new JSlider(20, 300, 100);
   

        sliderX.addChangeListener(e -> { sx = sliderX.getValue() / 100.0; lienzo.repaint(); });
        sliderY.addChangeListener(e -> { sy = sliderY.getValue() / 100.0; lienzo.repaint(); });

        controles.add(new JLabel(" PA LADO   (Sx):"));   //CAMBIO 3   //CAMBIO EL NOMBRE 
        controles.add(sliderX);
        controles.add(new JLabel(" PA ARRIBA (Sy):"));   //CAMBIO 4   //CAMBIO EL NOMBRE
        controles.add(sliderY);

        add(lienzo, BorderLayout.CENTER);
        add(controles, BorderLayout.WEST);  //cambio 5   //CAMBIO LA POSICION DE LOS CONTROLES DE BARRA 
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio6G2().setVisible(true));
    }
}
   
