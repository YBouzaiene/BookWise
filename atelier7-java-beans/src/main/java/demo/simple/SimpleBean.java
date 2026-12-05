package demo.simple;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.io.Serializable;

/**
 * Atelier 7 - exemple de bean graphique issu de l'enonce.
 *
 * SimpleBean herite de Canvas : c'est un composant AWT, donc serialisable,
 * avec une propriete "color" (getter/setter) et un constructeur sans argument
 * qui initialise l'etat par defaut.
 */
public class SimpleBean extends Canvas implements Serializable {

    private static final long serialVersionUID = 1L;

    private Color color = Color.green;

    /** property getter method */
    public Color getColor() {
        return color;
    }

    /** property setter method. Sets new SimpleBean color and repaints. */
    public void setColor(Color newColor) {
        color = newColor;
        repaint();
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(color);
        g.fillRect(20, 5, 20, 30);
    }

    /** Constructor sets inherited properties */
    public SimpleBean() {
        setSize(60, 40);
        setBackground(Color.red);
    }
}
