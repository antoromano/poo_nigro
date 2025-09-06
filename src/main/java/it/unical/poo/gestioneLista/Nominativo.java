package poo.gestioneLista;

import java.util.Arrays;

public class Nominativo implements Comparable<Nominativo> {

    final String nome;
    final String cognome;
    final int codice;

    public Nominativo(String nome, String cognome, int codice) {
        if (codice <= 0)
            throw new IllegalArgumentException();
        this.nome = nome;
        this.cognome = cognome;
        this.codice = codice;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getCodice() {
        return codice;
    }

    @Override
    public boolean equals(Object x) {
        if (this == x)
            return true;
        if (!(x instanceof Nominativo))
            return false;
        Nominativo n = (Nominativo) x;
        return n.getCodice() == this.getCodice();
    }

    @Override
    public String toString() {
        return "\nPERSONA:" + this.getCognome() + " " + this.getNome() + " CODICE= " + this.getCodice();
    }

    @Override
    public int hashCode() {
        return this.getCodice();
    }

    @Override
    public int compareTo(Nominativo o) {
        if (!this.getCognome().equals(o.getCognome())) {
            String a = this.getCognome();
            String b = o.getCognome();
            String[] arr = { a, b };
            Arrays.sort(arr);
            if (arr[0] == a)
                return -1;
            else {
                return 1;
            }
        } // compara per cognome
        else if (!this.getNome().equals(o.getNome())) {
            String c = this.getNome();
            String d = o.getNome();
            String[] arr2 = { c, d };
            Arrays.sort(arr2);
            if (arr2[0] == c)
                return -1;
            else {
                return 1;
            }
        } // compara per nome
        return 0;
    }

    public static void main(String[] args) {
        Nominativo a1 = new Nominativo("Antonio", "Romano", 1);
        Nominativo a2 = new Nominativo("Antonio", "Banana", 2);
        Nominativo a3 = new Nominativo("Zorro", "Zurli", 3);

        ListaConcatenata<Nominativo> l = new ListaConcatenata<Nominativo>();
        System.out.println(l.toString());
        l.add(a3);
        l.add(a1);
        l.add(a2);
        System.out.println(l.toString());

        l.remove(a2);
        System.out.println(l.toString());

    }
}
