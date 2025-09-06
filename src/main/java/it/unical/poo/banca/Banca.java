package poo.banca;

import java.io.IOException;
import java.util.Iterator;

public interface Banca extends Iterable<ContoBancario> {
    default int size() {
        int c = 0;
        for (ContoBancario cb : this) {
            c++;
        }
        return c;
    }

    default void svuota() {
        Iterator<ContoBancario> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    void aggiungiConto(ContoBancario cb);

    void rimuoviConto(ContoBancario cb);

    void rimuoviConto(int i);

    int indexOf(ContoBancario cb);

    ContoBancario getConto(int i);

    void salva(String nome_file) throws IOException;

    void carica(String nome_file) throws IOException;
}