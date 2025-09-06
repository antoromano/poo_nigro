package poo.iodialog;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.View;

import poo.agendina.Nominativo;
import poo.file.ObjectFile;
import poo.util.ArrayVector;

public class IODialog {

    public static void Copia(FileInputStream source, FileOutputStream dest) throws IOException {
        int dato;
        for (;;) {
            dato = source.read();
            if (dato == -1)
                break;
            dest.write(dato);

        }
        source.close();
        dest.close();
    }

    public static void Copia(String source, String dest) throws IOException {
        InputStream risorsa = new FileInputStream(source);
        OutputStream destinazione = new FileOutputStream(dest);
        int dato;
        for (;;) {
            dato = risorsa.read();
            if (dato == -1)
                break;
            destinazione.write(dato);

        }
        risorsa.close();
        destinazione.close();
    }

    public static void FileInteri(String nome_file) throws FileNotFoundException, IOException {
        FileOutputStream fl = new FileOutputStream(nome_file);
        DataOutputStream dos = new DataOutputStream(fl);
        System.out.println("Fornisci una serie di interi, uno perl linea. Solo Invio Termina");
        Scanner sc = new Scanner(System.in);
        for (;;) {
            System.out.print("Int> ");
            String input = sc.nextLine();
            if (input.length() == 0) {
                break;
            }
            dos.writeInt(Integer.parseInt(input));
        }
        dos.close();
    }

    public static void fileInteri(String nome_file) throws IOException {
        ObjectFile<Integer> of = new ObjectFile<Integer>(nome_file, ObjectFile.Modo.SCRITTURA);
        System.out.println("Fornisci una serie di interi, uno perl linea. Solo Invio Termina");
        Scanner sc = new Scanner(System.in);
        for (;;) {
            System.out.print("Int> ");
            String input = sc.nextLine();
            if (input.length() == 0) {
                break;
            }
            of.put(Integer.parseInt(input));
        }
        of.close();

        System.out.println("Contenuto del file: " + of);
    }

    public static void leggiFile(String nome_file) throws IOException {
        ObjectFile<Integer> of = new ObjectFile<Integer>(nome_file, ObjectFile.Modo.LETTURA);
        System.out.println();
        System.out.println("Contenuto del file" + nome_file);
        int x = 0;
        for (;;) {
            try {
                x = of.peek();
            } catch (EOFException e) {
                break;
            }
            System.out.println(x);
            of.get();
            if (of.eof())
                break;
        }
        of.close();

    }

    public static int SommaInteri(String nome_file) throws FileNotFoundException, IOException, EOFException {
        DataInputStream dis = new DataInputStream(new FileInputStream(nome_file));
        int somma = 0;
        for (;;) {
            try {
                somma = somma + dis.readInt();
            } catch (EOFException e) {
                dis.close();
                break;
            }
        }
        return somma;
    }

    /*
     * public static void Ordina1(String nome_file) throws IOException {
     * DataInputStream source = new DataInputStream(new FileInputStream(nome_file));
     * LinkedList<> l = new LinkedList<>(); DataOutputStream dest = new
     * DataOutputStream(new FileOutputStream(nome_file)); int x; for (;;) { try { x
     * = source.readInt(); } catch (EOFException e) { break; }
     * 
     * for (int e : l) { if (e > x) { l.add(l.indexOf(e), x); break; } } }
     * 
     * 
     * }
     */

    public static void ViewFileInt(String nome_file) throws IOException, FileNotFoundException, EOFException {
        DataInputStream dis = new DataInputStream(new FileInputStream(nome_file));
        System.out.println();
        System.out.println("Contenuto del file");
        int x = 0;
        for (;;) {
            try {
                x = dis.readInt();
            } catch (EOFException e) {
                break;
            }
            System.out.println(x);
        }
        dis.close();
    }

    public static boolean esiste(String nome_file, int x) throws IOException {
        RandomAccessFile f = new RandomAccessFile(nome_file, "r");
        long inf = 0, sup = (f.length() / 4) - 1;
        boolean result = false;

        for (;;) {
            if (inf > sup)
                break;
            long med = (inf + sup) / 2;
            f.seek(med * 4);
            int elem = f.readInt();
            if (elem == x) {
                result = true;
                break;
            }
            if (elem > x)
                sup = med - 1;
            else
                inf = med + 1;
        }
        f.close();
        return result;
    }

    public static void AggiornamentoSelettivo() throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome file= ");
        String nome = sc.nextLine();
        System.out.print("Intero da aggiungere");
        int x = sc.nextInt();
        inserisci(nome, x);
    }

    public static void inserisci(String nome, int x) throws IOException {
        RandomAccessFile raf = new RandomAccessFile(nome, "r");
        DataOutputStream tmp = new DataOutputStream(new FileOutputStream("Imp"));
        long pos = 0;
        int y = 0;
        boolean flag = false;
        while (pos < raf.length() && !flag) {
            y = raf.readInt();
            if (y > x)
                flag = true;
            else {
                tmp.writeInt(y);
                pos = raf.getFilePointer();
            }
        }
        tmp.writeInt(x);
        if (flag) {
            for (;;) {
                tmp.writeInt(y);
                pos = raf.getFilePointer();
                if (pos == raf.length())
                    break;
                y = raf.readInt();
            }
        }
        tmp.close();
        raf.close();
    }

    public static void main(String... args) throws IOException {
        fileInteri("numeri.txt");
        fileInteri("numeri2.txt");
        fileInteri("numeri3.txt");
        poo.util2.MergeFile.main2("numeri.txt", "numeri2.txt", "numeri3.txt");
        leggiFile("numeri3.txt");

    }

}
