package poo.agendina;

import poo.agendina.*;

import java.io.IOException;
import java.util.*;

public class GestioneAgendina {
    static Agendina agenda = new AgendinaVector();
    static String linea;
    static StringTokenizer st;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        System.out.println("Programma Agendina Telefonica");
        comandi();
        ciclo: for (;;) {
            System.out.println(">>");
            linea = sc.nextLine();
            st = new StringTokenizer(linea, " ");
            String comando = st.nextToken();
            switch (comando) {
                case "Q":
                    quit();
                    break ciclo;
                case "A":
                    aggiungiNominativo();
                    break;
                case "R":
                    rimuoviNominativo();
                    break;
                case "T":
                    ricercaTelefono();
                    break;
                case "P":
                    ricercaPersona();
                    break;
                case "E":
                    mostraElenco();
                    break;
                case "S":
                    salva();
                    break;
                case "C":
                    carica();
                    break;
                default:
                    errore();
            }
        }
    }

    public static void aggiungiNominativo() {
        try {
            String cog = st.nextToken().toUpperCase();
            String nom = st.nextToken().toUpperCase();
            String pre = st.nextToken();
            String tel = st.nextToken();
            Nominativo n = new Nominativo(cog, nom, pre, tel);
            agenda.aggiungi(n);
        } catch (Exception e) {
            System.out.println("Dati incompleti");
        }
    }

    public static void comandi() {
        System.out.println();
        System.out.println("Comandi ammessi: ");
        System.out.println("A(aggiungi cog nom pre tel");
        System.out.println("R(rimuovi cog nom");
        System.out.println("T(telefono cog nom");
        System.out.println("P(persona pre tel");
        System.out.println("E(elenco)");
        System.out.println("S(salva nomefile)");
        System.out.println("C(carica nomefile");
        System.out.println("Q(quit)");
        System.out.println();
    }

    public static void errore() {
        System.out.println("Comando Sconosciuto");
        comandi();
    }

    public static void rimuoviNominativo() {
        try {
            String cog = st.nextToken().toUpperCase();
            String nom = st.nextToken().toUpperCase();
            agenda.rimuovi(new Nominativo(cog, nom, "", ""));
        } catch (Exception e) {
            System.out.println("Dati incompleti");
        }
    }

    public static void ricercaTelefono() {
        try {
            String cog = st.nextToken().toUpperCase();
            String nom = st.nextToken().toUpperCase();
            Nominativo n = (Nominativo) agenda.cerca(new Nominativo(cog, nom, "", ""));
            if (n == null)
                System.out.println(n.getPrefisso() + "-" + n.getTelefono());
        } catch (Exception e) {
            System.out.println("Dati incompleti");
        }
    }

    public static void ricercaPersona() {
        try {
            String pref = st.nextToken();
            String tel = st.nextToken();
            Object n = agenda.cerca(pref, tel);
            if (n == null)
                System.out.println(((Nominativo) n).getCognome() + "-" + ((Nominativo) n).getNome());
            else
                System.out.println("Dati incompleti");
        } catch (Exception e) {
            System.out.println("Dati incompleti");
        }
    }

    public static void mostraElenco() {
        System.out.println(agenda);
    }

    public static void salva() throws IOException {
        String nomeFile = null;
        try {
            nomeFile = st.nextToken();
        } catch (Exception e) {
            System.out.println("Dati incompleti");
            return;
        }
        try {
            agenda.salva(nomeFile);
        } catch (IOException ioe) {
            System.out.println("Errore Salvataggio");
        }
    }

    public static void carica() throws IOException {
        String nomeFile = null;
        try {
            nomeFile = st.nextToken();
        } catch (Exception e) {
            System.out.println("Dati incompleti");
            return;
        }
    }

    public static void quit() throws IOException {
        System.out.println("Vuoi Salvare il contenuto dell'agenda prima di terminare? (y/n)");
        String yesno = sc.nextLine();
        if (yesno.toLowerCase().equals("y")) {
            String nomeFile = null;
            do {
                try {
                    System.out.print("nome file= ");
                    nomeFile = sc.nextLine();
                } catch (Exception e) {
                    nomeFile = null;
                }
                if (nomeFile == null || nomeFile.length() == 0) {
                    System.out.println("Errore di input.Ridarre il nome del file.");
                }
            } while (nomeFile == null || nomeFile.length() == 0);
            try {
                agenda.salva(nomeFile);
            } catch (IOException ioe) {
                System.out.println("Errore Salvataggio");
            }
        }
    }
}
