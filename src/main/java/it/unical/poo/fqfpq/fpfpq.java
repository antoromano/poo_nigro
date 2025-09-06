package poo.fqfpq;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import poo.util2.GestoreTesto;

public class fpfpq {
    // mappa :::> (chiave:parola p , valore:frequenza n di p) per fp
    // mappa :::> (chiave:parola p , valore:sotto-mappa(parola q,frequenza n in cui
    // q è dopo p)) per fpq

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        String nomeFile = null;
        File f = null;
        do {
            System.out.print("Nome file testo: ");
            nomeFile = sc.nextLine();
            f = new File(nomeFile);
            if (!f.exists())
                System.out.println("File " + nomeFile + " inesistente!  Ridarlo");
        } while (!f.exists());

        GestoreTesto gt = new GestoreTesto(nomeFile, "\\W+");

        Statistica stat = new StatisticaMap();

        GestoreTesto.Simbolo sim = gt.prossimoSimbolo();
        String ppre = null;

        while (sim != GestoreTesto.Simbolo.EOF) {
            String pcor = gt.getString().toUpperCase();
            stat.arrivoParola(pcor);
            if (ppre != null) {
                stat.paroleConsecutive(ppre, pcor);
            }
            ppre = pcor;
            sim = gt.prossimoSimbolo();
        }
        System.out.print("Parola Target: ");
        String target = sc.nextLine().toUpperCase();
        sc.close();

        System.out.println("Statistica d'uso delle parole: ");
        System.out.println(stat);

        PrintWriter pw = new PrintWriter(new FileWriter("numeri.txt"));
        pw.println(stat);
        pw.close();
    }
}
