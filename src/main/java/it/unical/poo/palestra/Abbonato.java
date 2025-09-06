package poo.palestra;

import java.util.ArrayList;

public class Abbonato {
    private final String nome;
    private final String cognome;
    private ArrayList<Abbonamento> abbonamenti;

    public Abbonato(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        abbonamenti = new ArrayList<Abbonamento>();
    }

    public String getNome() {
        return this.nome;
    }

    public String getCognome() {
        return this.cognome;
    }

    public ArrayList<Abbonamento> getAbbonamenti() {
        ArrayList<Abbonamento> copia = new ArrayList<Abbonamento>();
        for (Abbonamento b : abbonamenti) {
            copia.add(b);
        }
        return copia;
    }

    public double getSpesa() {
        double tot = 0;
        for (Abbonamento a : this.abbonamenti) {
            tot = tot + a.getCosto();
        }
        return tot;
    }

    public String toString() {
        String r = "Nome : " + nome + " Cognome : " + cognome;
        return r;
    }

}
