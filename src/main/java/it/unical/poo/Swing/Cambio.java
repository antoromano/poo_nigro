package poo.Swing;

import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

public class Cambio {
    public static void main(String... args) {
        FinestraCambio fc = new FinestraCambio();
        fc.setVisible(true);
    }
}

class Ascoltatore implements ActionListener {
    private JTextField lire, euro;
    private final float costante = 1936.27f;

    public Ascoltatore(JTextField lire, JTextField euro) {
        this.lire = lire;
        this.euro = euro;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == euro) {
            float eur = Float.parseFloat(euro.getText());
            float lit = Math.round(eur * costante);
        } else if (e.getSource() == lire) {
            float eur = Float.parseFloat(lire.getText());
        }
    }

}

class FinestraCambio extends JFrame {
    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private final float costante = 1936.27f;
    private JTextField lire, euro;

    public FinestraCambio() {
        setTitle("Cambio Lira-Euro");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 200);
        setLocation(500, 500);

        JPanel p = new JPanel();
        p.add(new JLabel("Euro:"));
        p.add(new JTextField("", 10));
        p.add(new JLabel("Lire:"));
        p.add(new JTextField("", 10));
        add(p, BorderLayout.NORTH);
        // le finestre sono anche ascoltatori di ActionListene
        Ascoltatore a = new Ascoltatore(lire, euro);
        euro.addActionListener(a);
        lire.addActionListener(a);
    }
}
