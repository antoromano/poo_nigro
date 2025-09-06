package poo.backtracking;

import java.util.ArrayList;
import java.util.Random;

public class Labirinto {
    private int[][] labirinto;// 1 nei blocchi , 0 nei passaggi liberi,-1 dove siamo noi;
    private int n;// numero righe/colonne
    private int size; // numero caselle

    public Labirinto() {
        labirinto = new int[50][50];
        for (int i = 0; i < 50; i++) {
            for (int j = 0; j < 50; j++) {
                labirinto[i][j] = 0;
            }
        }
        this.size = 50 * 50;
        this.n = 50;
        generaBlocchi();
        labirinto[0][0] = -1;
    }// default

    public Labirinto(int n) {
        if (n <= 1)
            throw new IllegalArgumentException();
        labirinto = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                labirinto[i][j] = 0;
            }
        }
        this.size = n * n;
        this.n = n;
        generaBlocchi();
        labirinto[0][0] = -1;
    }

    private void generaBlocchi() {
        int b = (size / 2) - n;
        b = b + 2;
        Random g = new Random();
        int r;
        int c;
        cc: while (b > 0) {
            r = g.nextInt(n);
            c = g.nextInt(n);
            if ((r == 0 && c == 0) || (r == n - 1 && c == n - 1)) {
                continue cc;
            }
            labirinto[r][c] = 1;
            b--;
        }
    }// genera (size/2 - n) blocchi casualmente tranne in 0,0 e n-1,n-1

    public String toString() {
        String r = "";
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                r = r + " " + labirinto[i][j] + " ";
            }
            r = r + "\n ";
        }
        return r;
    }

    public int hashCode() {
        int h = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (labirinto[i][j] == 1) {
                    h = h + (i * 2);
                    h = h + (j * 3);
                }
            }
        }
        return h;
    }

    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Labirinto))
            return false;
        Labirinto l = (Labirinto) o;
        return l.hashCode() == this.hashCode();
    }

    private class Punto {
        int r;
        int c;

        public Punto(int r, int c) {
            this.r = r;
            this.c = c;
        }

        public String toString() {
            return "Punto" + "<" + r + "," + c + ">";
        }
    }

    private ArrayList<Punto> sfattibili(Punto p) {
        if (sonoArrivato(p))
            return null;
        if (p.r < 0 || p.c < 0 || p.r >= n || p.c >= n)
            throw new IllegalArgumentException();
        ArrayList<Punto> l = new ArrayList<>();
        if (p.r > 0) {
            if (labirinto[p.r - 1][p.c] == 0) {
                Punto n = new Punto(p.r - 1, p.c);
                l.add(n);
            }
        } // su
        if (p.c < n - 1) {
            if (labirinto[p.r][p.c + 1] == 0) {
                Punto n = new Punto(p.r, p.c + 1);
                l.add(n);
            }
        } // dx
        if (p.c > 0) {
            if (labirinto[p.r][p.c - 1] == 0) {
                Punto n = new Punto(p.r, p.c - 1);
                l.add(n);
            }
        } // sx
        if (p.r < n - 1) {
            if (labirinto[p.r + 1][p.c] == 0) {
                Punto n = new Punto(p.r + 1, p.c);
                l.add(n);
            }
        } // giu
          // System.out.println(p + l.toString());
        return l;
    }

    private boolean sonoArrivato(Punto p) {
        if (p.r < 0 || p.c < 0 || p.r >= n || p.c >= n)
            throw new IllegalArgumentException();
        return (p.r == n - 1) && (p.c == n - 1);
    }

    private String scriviSoluzione(ArrayList<Punto> sfatte) {
        String r = "";
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                r = r + " " + labirinto[i][j] + " ";
            }
            r = r + "\n ";
        }
        return r;
    }

    private boolean assegnabile(Punto att, Punto scelta) {
        // if (att.c == n - 1 && att.r == n - 1)return false;
        if (labirinto[scelta.r][scelta.c] == 1)
            return false;
        if (labirinto[scelta.r][scelta.c] == -1)
            return false;
        if (Math.abs(scelta.c - att.c) > 1)
            return false;
        if (Math.abs(scelta.r - att.r) > 1)
            return false;
        return true;
    }

    private void assegna(Punto att, Punto scelta) {
        labirinto[scelta.r][scelta.c] = -1;
    }

    private void deassegna(Punto scelta) {
        labirinto[scelta.r][scelta.c] = 0;
    }

    private void tentativo(ArrayList<Punto> sfatte, Punto att) {
        ArrayList<Punto> sfattibili = sfattibili(att);
        if (sfattibili == null) {
            String s = scriviSoluzione(sfatte);
            System.out.println(s);
            return;
        }
        for (Punto scelta : sfattibili) {
            if (assegnabile(att, scelta)) {
                assegna(att, scelta);
                sfatte.add(scelta);
            }
            if (sonoArrivato(att)) {
                String s = scriviSoluzione(sfatte);
                System.out.println(s);
            } else {
                tentativo(sfatte, scelta);
            }
            deassegna(scelta);
        }
    }

    public void risolvi() {
        tentativo(new ArrayList<Punto>(), new Punto(0, 0));
    }

    public static void main(String[] args) {
        Labirinto l = new Labirinto(4);
        System.out.println(l.toString());
        l.risolvi();

    }
}
