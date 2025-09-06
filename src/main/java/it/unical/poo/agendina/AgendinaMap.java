package poo.agendina;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class AgendinaMap extends AgendinaAstratta {

    Map<Nominativo, Nominativo> tabella = new TreeMap<>();

    public int size() {
        return tabella.size();
    }

    public void aggiungi(Nominativo n) {
        tabella.put(n, n);
    }

    public Iterator<Nominativo> iterator() {
        return tabella.values().iterator();
    }

    public void remove(Nominativo n) {
        if (tabella.containsKey(n))
            tabella.remove(n);
    }

    public Nominativo cerca(Nominativo n) // 2^32 = 2^10*2^10*2^10*2^2 = 4 GB = 32 ricerche binarie
    {
        return null;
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
