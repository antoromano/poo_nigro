package poo.esami;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Spalmatore {
    String nomeFile;
    int len;
    Map<String, Integer> mappa = new TreeMap<>();
    ArrayList<String> lista = new ArrayList<>();

    public Spalmatore(String nomeFile) {
        this.nomeFile = nomeFile;
    }

    public void risolvi() throws IOException {
        creaMappa(nomeFile);
        trovaLen();
        giustifica();
    }

    private void giustifica() throws IOException {
        BufferedWriter fw = new BufferedWriter(new FileWriter("testoris.txt"));
        int x;
        int cont;
        char[] array;
        c: for (String riga : lista) {
            cont = 0;
            x = len - mappa.get(riga);
            array = riga.toCharArray();
            if (array.length == len) {
                fw.write(riga + '\n');
                fw.flush();
                continue c;
            }
            if (array[array.length - 1] == '.') {
                fw.write(riga + '\n');
                fw.flush();
                continue c;
            }
            for (int i = 0; i < array.length; i++) {
                if (array[i] == ' ') {
                    cont++;
                }
            }
            for (char c : array) {
                if (c == ' ') {
                    fw.write(c);
                    int d = (x / cont);
                    while (d > 0) {
                        fw.write(' ');
                        d--;
                    }
                }
                if (c == '\r' || c == '\n')
                    break;
                fw.write(c);
            }
            fw.write('\n');
            fw.flush();
        }
    }

    private int trovaLen() {
        len = 0;
        int x = 0;
        for (String s : lista) {
            x = mappa.get(s);
            if (x > len) {
                len = x;
            }
        }
        return len;
    }

    public void asciiToChar(String nomeFile) throws IOException {
        FileReader fr = new FileReader(nomeFile);
        int x;
        do {
            x = fr.read();
            System.out.println(x + "-> " + (char) x);
        } while (x != -1);
    }

    private void creaMappa(String nomeFile) throws IOException {
        FileReader fr = new FileReader(nomeFile);
        int cont;
        int x = fr.read();
        String r;
        while (x != -1) {
            cont = 0;
            r = "";
            while (true) {
                if (x == 13) {
                    fr.read();
                    break;
                }
                if (x == -1)
                    break;
                r = r + (char) x;
                cont++;
                x = fr.read();
            }
            mappa.put(r, cont);
            lista.add(r);
            x = fr.read();
        }
        fr.close();
    }

    public static void main(String[] args) throws IOException {
        Scanner n = new Scanner(System.in);
        File f;
        String r;

        do {
            System.out.print("Scrivi nome file : ");
            r = n.nextLine();
            f = new File(r);
        } while (!f.exists());
        Spalmatore spalm = new Spalmatore(r);
        spalm.risolvi();
    }
}
