package poo.doppioFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Applicazione {
    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        File f1;
        do {
            System.out.print("Scrivi il nome del file con il testo: ");
            String s1 = s.nextLine();
            f1 = new File(s1);
        } while (!f1.exists());
        File f2;
        do {
            System.out.print("Scrivi il nome del file con le parole: ");
            String s2 = s.nextLine();
            f2 = new File(s2);
        } while (!f2.exists());

        BufferedReader b2 = new BufferedReader(new FileReader(f2));
        BufferedReader b1 = new BufferedReader(new FileReader(f1));

        ArrayList<Parola> supp = new ArrayList<>();
        while (true) {
            String ss = b2.readLine();
            if (ss != null) {
                supp.add(new Parola(ss));
            } else {
                break;
            }
        }
        supp.sort(new ComparatoreL());

        ArrayList<Parola> testo = new ArrayList<>();
        FileReader fr = new FileReader(f1);

    }
}
