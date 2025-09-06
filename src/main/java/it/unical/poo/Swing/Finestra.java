package poo.Swing;

import javax.swing.*;
import javax.swing.event.MouseInputListener;

import java.awt.*;
import java.awt.event.*;

public class Finestra extends JFrame implements ActionListener {

    JButton bianco, rosso, verde;
    Color c;
    JPanel p;
    Ascoltatore a;

    public Finestra() {
        JFrame f = new JFrame("Ciao");
        f.setSize(800, 300);
        f.setLocation(500, 500);
        f.setVisible(true);
        f.setResizable(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        p = new JPanel();
        bianco = new JButton("Bianco");
        rosso = new JButton("Rosso");
        verde = new JButton("Verde");
        a = new Ascoltatore();
        bianco.addActionListener(a);
        rosso.addActionListener(a);
        verde.addActionListener(a);
        p.add(bianco);
        p.add(rosso);
        p.add(verde);
        add(p, BorderLayout.CENTER);

    }

    public static void main(String... args) {
        Finestra f = new Finestra();
    }

    class Ascoltatore implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == bianco) {
                c = new Color(255, 255, 255);

            } else if (e.getSource() == rosso) {
                c = new Color(255, 0, 0);
                p.repaint();
            } else if (e.getSource() == verde) {
                c = new Color(0, 255, 0);
                p.repaint();
            }
        }

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub

    }
}
