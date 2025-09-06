package poo.util2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class IOBase {
    BufferedReader br;
    BufferedWriter bw;

    public IOBase(String nomeFile) throws FileNotFoundException {
        br = new BufferedReader(new FileReader(nomeFile));
    }

    public String leggiProxLinea() throws IOException {
        String r = "";
        try {
            r = br.readLine();
        } catch (IOException e) {
            System.out.println("Fine del file");
        }
        return r;
    }// legge le righe una per volta come la next di un iteratore

    public String leggiTutto() throws IOException {
        String r = null;
        while (true) {
            String s = br.readLine();
            r = r + " " + s;
            if (s == null)
                break;
        }
        return r;
    }

    public void scriviStringa(String nomeFile, String daScrivere) throws IOException {
        FileWriter fl = new FileWriter(nomeFile);
        bw = new BufferedWriter(fl);

    }
}
