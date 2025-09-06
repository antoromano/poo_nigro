package poo.banca;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public abstract class BancaAstratta implements Banca {

    public void salva(String nome_file) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nome_file));
        for (ContoBancario c : this)
            oos.writeObject(c);
        oos.close();
    }

    public void carica(String nome_file) throws IOException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nome_file));
        ContoBancario cb = null;
        this.svuota();
        for (;;) {
            try {
                cb = (ContoBancario) ois.readObject();
                this.aggiungiConto(cb);
            } catch (ClassNotFoundException e1) {
                e1.printStackTrace();
                throw new IOException();
            } catch (ClassCastException e2) {
                e2.printStackTrace();
                throw new IOException();
            } catch (EOFException e3) {
                break;
            }
        }
        ois.close();
    }

}
