package poo.agendina;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class AgendinaSet extends AgendinaAstratta {

    private Set<Nominativo> tabella = new TreeSet();

    public int size() {
        return tabella.size();
    }

    public void svuota() {
        tabella.clear();
    }

    public Iterator<Nominativo> iterator() {
        return tabella.iterator();
    }

    public void aggiungi(Nominativo n) {
        tabella.remove(n);
        tabella.add(n);
    }

    @Override
    public void aggiungi(Object n) {
        // TODO Auto-generated method stub

    }

    @Override
    public Object cerca(Object n) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Object cerca(int i) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Object cerca(String prefisso, String telefono) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void salva(String nomeFile) throws IOException {
        // TODO Auto-generated method stub

    }

    @Override
    public void ripristina(String nomeFile) throws FileNotFoundException, IOException {
        // TODO Auto-generated method stub

    }
}
