package poo.util2;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class GestoreTesto {
    public enum Simbolo {
        WORD, EOF
    } // indica se lo scanner ritorna una parola o la fine del file

    private boolean EOF = false; // se è true il file è finito e lo scanner viene chiuso
    private String linea = null;
    private Scanner input, scan;
    private int numeroLineaCorrente; // contatore di righe di testo del file
    private String word, delim; // delim è la regex attraverso la quale analizziamo il file di testo

    public GestoreTesto(String nomeFile, String delim) throws IOException {
        input = new Scanner(nomeFile);
        this.delim = delim;
    }

    private void avanza() {
        try {
            if (linea == null || !scan.hasNext()) {
                linea = input.nextLine();
                numeroLineaCorrente++;
                System.out.println(numeroLineaCorrente + ": " + linea);
                scan = new Scanner(linea);
                scan.useDelimiter(delim);
            }
        } catch (Exception ioe) { // se cattura la eof exception chiude lo scanner
            EOF = true;
            input.close();
        }
    }

    public Simbolo prossimoSimbolo() throws IOException {
        do {
            avanza();
        } while (!EOF && !scan.hasNext());
        if (EOF)
            return Simbolo.EOF;
        word = scan.next();
        return Simbolo.WORD;
    }

    public String getString() {
        return word;
    }

    public int getNumeroLinea() {
        return numeroLineaCorrente;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("nome file:");
        String nomeFile = sc.nextLine();
        File f = new File(nomeFile);
        GestoreTesto gs = new GestoreTesto(nomeFile, "\\W+");
        String par = null;
        GestoreTesto.Simbolo s = gs.prossimoSimbolo();
        while (s != GestoreTesto.Simbolo.EOF) {
            par = gs.getString();
            System.out.print(par + " ");
            s = gs.prossimoSimbolo();
        }
        sc.close();
    }
}
