package poo.agendina;

public class Nominativo implements Comparable<Nominativo> {

    private String cognome;
    private String nome;
    private String prefisso;
    private String telefono;

    public Nominativo(String cognome, String nome, String prefisso, String telefono) {
        this.cognome = cognome;
        this.nome = nome;
        this.prefisso = prefisso;
        this.telefono = telefono;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getPrefisso() {
        return prefisso;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public boolean equals(Object x) {
        if (!(x instanceof Nominativo))
            return false;
        if (x == this)
            return true;
        Nominativo n = (Nominativo) x;
        return this.cognome.equals(n.cognome) && this.nome.equals(n.nome);
    }

    public boolean equals2(Object x) {
        if (!(x instanceof Nominativo))
            return false;
        if (x == this)
            return true;
        Nominativo n = (Nominativo) x;
        return this.prefisso.equals(n.prefisso) && this.telefono.equals(n.telefono);
    }

    public String toString() {
        return cognome + " " + nome + " " + prefisso + " " + telefono;
    }

    @Override
    public int compareTo(Nominativo o) {
        if (this.cognome.compareTo(o.cognome) < 0 || this.cognome.equals(o.cognome) && this.nome.compareTo(o.nome) < 0)
            return -1;

        if (this.equals(o))
            return 0;
        return 1;
    }

    public int hashCode() {
        final int M = 83;
        int h = cognome.hashCode() * M + nome.hashCode();
        return h;
    }

}
