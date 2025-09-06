package poo.esami;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Testo {
    private String nomeFile;
    private File file;
    private FileReader fr;
    private BufferedReader bf;
    private TreeMap<String, Integer> risultato;

    public Testo(String nomeFile) throws IOException {
        this.nomeFile = nomeFile;
        this.file = new File(nomeFile);
        this.fr = new FileReader(this.file);
        this.bf = new BufferedReader(this.fr);
        risolvi();
    }

    private void risolvi() throws IOException {
        String riga = bf.readLine();
        while (riga != null) {

        }

    }

    public String getNomeFile() {
        return nomeFile;
    }

    public TreeMap<String, Integer> getMappa() {
        return risultato;
    }

    @Override
    public String toString() {
        String r = "";
        Set<String> key = risultato.keySet();
        for (String s : key) {
            r = r + s + "=" + risultato.get(s) + " volte. \n";
        }
        return r;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Testo))
            return false;
        Testo t = (Testo) o;
        return this.hashCode() == t.hashCode();
    }

    @Override
    public int hashCode() {
        int h = 0;
        Set<String> key = risultato.keySet();
        for (String s : key) {
            h = h * s.length();
            h = h * risultato.get(s);
        }
        return h;
    }

    public static void main(String[] args) throws IOException {
        Scanner n = new Scanner(System.in);
        String nome = n.nextLine();
        File f = new File(nome);
        if (f.exists()) {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String s = br.readLine();
            String ss;
            StringTokenizer st = new StringTokenizer(s);
            System.out.println(st.countTokens());
            for (int i = 0; i <= st.countTokens(); i++) {
                System.out.println(st.nextToken());
            }

        } else {
            System.out.println("Il file non esiste");
        }
    }
}
