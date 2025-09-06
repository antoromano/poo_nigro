package poo.agendina;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;

public interface Agendina<Nominativo> extends Iterable<Nominativo> {
    default int size() {
        int c = 0;
        for (Nominativo x : this)
            c++;
        return c;
    }

    default void svuota() {
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    void aggiungi(Nominativo n);

    default void rimuovi(Nominativo n) {
        Iterator<Nominativo> it = this.iterator();
        while (it.hasNext()) {
            Nominativo q = it.next();
            it.next();
            if (q.equals(n)) {
                it.remove();
                break;
            }
        }
    }

    Nominativo cerca(Nominativo n);

    Nominativo cerca(int i);

    Nominativo cerca(String prefisso, String telefono);

    void salva(String nomeFile) throws IOException;

    void ripristina(String nomeFile) throws FileNotFoundException, IOException;
}
