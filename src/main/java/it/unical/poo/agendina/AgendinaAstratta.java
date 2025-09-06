package poo.agendina;

import java.io.*;

public abstract class AgendinaAstratta<Nominativo> implements Agendina<Nominativo> {
    public String toString() {
        StringBuilder sb = new StringBuilder(300);
        for (Nominativo n : this) {
            sb.append(n + "\n");
        }
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (!(o instanceof Agendina))
            return false;
        if (o == this)
            return true;
        AgendinaVector<Nominativo> a = (AgendinaVector<Nominativo>) o;
        if (a.size() != this.size())
            return false;

        for (int i = 0; i < a.size(); i++) {
            if (!(a.cerca(i).equals(this.cerca(i))))
                return false;
        }
        return true;
    }

    public void salva(String nome_file) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nome_file));
        for (Nominativo n : this) {
            oos.writeObject(n);
        }
        oos.close();
    }

    public void ripristina(String nome_file) throws IOException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nome_file));
        this.svuota();
        Nominativo n = null;
        for (;;) {
            try {
                n = (Nominativo) ois.readObject(); // va castizzato in quanto il file potrebbe anche coontenere un tipo
                                                   // diverso da agendina

            } catch (ClassNotFoundException e1) {
                throw new IOException();
            } catch (ClassCastException e2) {
                throw new IOException();
            } catch (EOFException e3) {
                break;
            }
            this.aggiungi(n);
        }
        ois.close();
    }
}
