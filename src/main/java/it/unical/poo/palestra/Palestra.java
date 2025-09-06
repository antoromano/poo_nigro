package poo.palestra;

import java.util.ArrayList;

public class Palestra extends Attività {

    private ArrayList<Abbonato> abbonati;
    private ArrayList<Abbonamento> listinoAbb;

    public Palestra(String nome) {
        super(nome);
        this.abbonati = new ArrayList<Abbonato>();
        this.listinoAbb = new ArrayList<Abbonamento>();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Abbonamento b : listinoAbb) {
            sb.append(b.toString());
        }
        sb.append("\n");
        for (Abbonato a : abbonati) {
            for (Abbonamento b : a.getAbbonamenti()) {
                sb.append(a.toString() + " lista abbonamenti: " + b.toString());
            }
        }
        return sb.toString();
    }

    public void addAbbonato(Abbonato a) {
        abbonati.add(a);
        this.setFatturato(a.getSpesa(), a.getAbbonamenti().size(), true);
    }

    public void delAbbonato(Abbonato a) {
        abbonati.remove(a);
        this.setFatturato(a.getSpesa(), a.getAbbonamenti().size(), false);
    }
}
