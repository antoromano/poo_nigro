package poo.palestra;

import poo.util.ConfrontoDouble;

public class Abbonamento {
    private double costo; // per per mese
    private int durata; // per mesi
    private String tipo;

    public Abbonamento(double costo, int durata, String tipo) {
        this.costo = costo;
        this.durata = durata;
        this.tipo = tipo;
    }

    public Abbonamento(Abbonamento a) {
        this.costo = a.getCosto();
        this.durata = a.getDurata();
        this.tipo = a.getTipo();
    }

    public double getCosto() {
        return this.costo;
    }

    public int getDurata() {
        return this.durata;
    }

    public String getTipo() {
        return this.tipo;
    }

    public double Guadagno() {
        return costo * durata;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Abbonamento))
            return false;
        if (o == this)
            return true;
        Abbonamento r = (Abbonamento) o;
        return this.getTipo().equals(r.getTipo()) && ConfrontoDouble.confronto(r.Guadagno(), this.Guadagno());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tipo : " + this.getTipo() + " - " + this.getDurata() + " mesi, Costotot = " + this.Guadagno());
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int h = this.hashCode();
        return h;
    }

}
