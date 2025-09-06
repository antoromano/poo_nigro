package poo.gestioneLista;

import java.util.Comparator;

public class ComparatoreNat implements Comparator<Nominativo> {

    @Override
    public int compare(Nominativo o1, Nominativo o2) {
        return o1.compareTo(o2);
    }

}
