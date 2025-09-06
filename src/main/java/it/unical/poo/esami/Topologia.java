package poo.esami;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Topologia {

    private ArrayList<Segmento> topo = new ArrayList<>();
    private ArrayList<Segmento> sol = new ArrayList<>();

    public Topologia(String nomeFile) throws IOException {
        File f = new File(nomeFile);
        if (!(f.exists()))
            throw new IllegalArgumentException("Il file è inesistente");
        BufferedReader br = new BufferedReader(new FileReader(f));
        String LINEA = "(x=\\d+\\s+yi=\\d+\\s+yf=\\d+|" + "x=\\d+\\s+yf=\\d+\\s+yi=\\d+|"
                + "yi=\\d+\\s+x=\\d+\\s+yf=\\d+|" + "yi=\\d+\\s+yf+\\d+\\s+x=\\d+|" + "yf=\\d+\\s+x=\\d+\\s+yi=\\d+|"
                + "yf=\\d+\\s+yi=\\d+\\s+x=\\d+|)";
        try {
            for (;;) {
                String linea = br.readLine();
                if (linea == null)
                    break;
                if (!linea.matches(LINEA))
                    throw new RuntimeException("File " + nomeFile + " scorretto!");

            }
        } finally {
            br.close();
        }
        br = new BufferedReader(new FileReader(nomeFile));
        for (;;) {
            String linea = br.readLine();
            if (linea == null)
                break;
            int x = 0, yi = 0, yf = 0;
            StringTokenizer st = new StringTokenizer(linea, " =");
            for (int i = 0; i < 3; i++) {
                String tk = st.nextToken();
                if (tk.equals("x"))
                    x = Integer.parseInt(st.nextToken());
                if (tk.equals("yi"))
                    x = Integer.parseInt(st.nextToken());
                if (tk.equals("yf"))
                    x = Integer.parseInt(st.nextToken());
            }
            topo.add(new Segmento(x, yi, yf));
        }
        br.close();
    }

    public void enumera() {
        if (topo.size() == 0)
            return;
        sol.add(topo.get(0));
        if (topo.size() == 1) {
            scriviSoluzione();
            return;
        }
        enumera(1);
    }

    private boolean assegnabile(int j, int i) {
        if (!topo.get(j).consecutivo(sol.get(i - 1)) || topo.get(j).getX() < sol.get(i - 1).getX())
            return false;
        for (int k = i - 1; k >= 0; --k)
            if (sol.get(k).equals(topo.get(j)))
                return false;
        return true;
    }// assegnabile

    private void assegna(int j, int i) {
        sol.add(i, topo.get(j));
    }// assegna

    private void deassegna(int j, int i) {
        sol.remove(i);
    }// deassegna

    private void enumera(int i) {
        // for( int j=i; j<topo.size(); ++j ) {//verifica facile di equivalenza col for
        // che segue
        for (int j = topo.indexOf(sol.get(sol.size() - 1)) + 1; j < topo.size(); ++j) {
            if (assegnabile(j, i)) {
                assegna(j, i);
                if (sol.get(i).equals(topo.get(topo.size() - 1)))
                    scriviSoluzione();
                else
                    enumera(i + 1);
                deassegna(j, i);
            }
        }
    }// enumera

    private void scriviSoluzione() {
        for (int i = 0; i < sol.size(); ++i) {
            System.out.print(sol.get(i).getX());
            if (i < sol.size() - 1)
                System.out.print("-");
        }
        System.out.println();
    }// scriviSoluzione

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome file topologia=");
        String nome = sc.nextLine();
        Topologia t = new Topologia(nome);
        System.out.println("START");
        t.enumera();
        System.out.println("END");
        sc.close();
    }

}
