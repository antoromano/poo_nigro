package poo.agendina;

import java.io.*;
import java.util.*;

import poo.util2.*;

public class AgendinaVector<Nominativo> implements Agendina<Nominativo> {
    private ArrayVector<Nominativo> tabella;

    public AgendinaVector() {
        this(100);
    }

    public AgendinaVector(int n) {
        if (n <= 0)
            throw new IllegalArgumentException();
        tabella = new ArrayVector<Nominativo>(n);
    }

    @Override
    public int size() {
        return tabella.size();
    }

    @Override
    public void svuota() {
        tabella.clear();
    }

    @Override
    public Nominativo cerca(int indice) {
        int cont = 0;
        for (Nominativo n : tabella) {
            if (indice == cont) {
                return n;
            }
            cont++;
        }
        return null;
    }

    @Override
    public void aggiungi(Nominativo n) {
        int i = 0;
        while (i < tabella.size() && ((String) tabella.get(i)).compareTo((String) n) < 0) {
            i++;
        }
        if (i < tabella.size() && tabella.get(i).equals(n)) {
            tabella.set(i, n);
        }
        tabella.add(n);

    }

    @Override
    public void rimuovi(Nominativo n) {
        int ind = -1;
        for (int i = 0; i < tabella.size(); i++) {
            if (tabella.get(i).equals(n)) {
                ind = i;
                break;
            }
        }
        if (ind == -1) {
            return;
        }
        tabella.remove(ind);
    }

    @Override
    public Nominativo cerca(Nominativo n) {
        int ind = -1;
        for (int i = 0; i < tabella.size(); i++) {
            if (tabella.get(i).equals(n)) {
                ind = i;
                break;
            }
        }
        if (ind == -1) {
            return null;
        }
        return tabella.get(ind);
    }

    @Override
    public Nominativo cerca(String prefisso, String telefono) {

        return null;
    }

    @Override
    public void salva(String nomeFile) throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter(nomeFile));
        for (int i = 0; i < tabella.size(); i++) {
            pw.println(tabella.get(i));
        }
        pw.close();
    }

    @Override
    public void ripristina(String nomeFile) throws IOException {
        tabella.clear();
        BufferedReader br = new BufferedReader(new FileReader(nomeFile));
        String linea = null;
        StringTokenizer st = null;
        String cog, nom, pre, tel;
        for (;;) {
            linea = br.readLine();
            if (linea == null)
                break;

        }
        br.close();
    }

    @Override
    public Iterator<Nominativo> iterator() {
        // TODO Auto-generated method stub
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(500);
        for (int i = 0; i < tabella.size(); i++) {
            sb.append(tabella.get(i) + "\n");
        }
        return sb.toString();
    }

}
