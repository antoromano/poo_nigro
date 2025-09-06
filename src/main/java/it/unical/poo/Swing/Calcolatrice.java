package poo.Swing;

import java.awt.LayoutManager;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;

public class Calcolatrice {
    public static void main(String... args) {
        FinestraCalcolatrice fc = new FinestraCalcolatrice();
        fc.setVisible(true);
    }
}

class FinestraCalcolatrice extends JFrame implements AncestorListener {
    public FinestraCalcolatrice() {
        setTitle("CALCOLATRICE");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel p = new JPanel();
        JLabel l = new JLabel("Risultato: ", JLabel.RIGHT);
        p.add(l);

    }

    @Override
    public void ancestorAdded(AncestorEvent event) {
        // TODO Auto-generated method stub

    }

    @Override
    public void ancestorRemoved(AncestorEvent event) {
        // TODO Auto-generated method stub

    }

    @Override
    public void ancestorMoved(AncestorEvent event) {
        // TODO Auto-generated method stub

    }
}
