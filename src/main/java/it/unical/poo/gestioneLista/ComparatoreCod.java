package poo.gestioneLista;

import java.util.Comparator;

public class ComparatoreCod implements Comparator<Nominativo> {

    @Override
    public int compare(Nominativo o1, Nominativo o2) {
        if (o1.getCodice() < o2.getCodice()) {
            return -1;
        } else if (o1.getCodice() > o2.getCodice()) {
            return 1;
        }
        return 0;
    }

}
