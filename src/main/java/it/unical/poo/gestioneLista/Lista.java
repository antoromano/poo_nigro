package poo.gestioneLista;

import java.util.Comparator;

public interface Lista<T> extends Iterable<Nominativo> {
    void clear();// svuota

    int getSize();// dimensioni

    void sort(Comparator<Nominativo> c);// ordine secondo comparatore c

    void sortCodici();// ordina la collezione per codici

    void sort();// ordinamento naturale

    void add(Nominativo n);// aggiunta

    Nominativo remove(Nominativo n);// rimozione

    boolean cerca(Nominativo n);// cerca e torna boolean

    Nominativo ricerca(Nominativo n);// cerca e torna l'oggetto se presente
}
