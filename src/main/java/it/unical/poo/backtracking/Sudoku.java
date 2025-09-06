package poo.backtracking;

import java.util.ArrayList;
import java.util.Random;

public class Sudoku {
    int[][] matrice;

    public Sudoku() {
        matrice = new int[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                matrice[i][j] = 0;
            }
        }
    }

    public String toString() {
        String r = "";
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                r = r + matrice[i][j] + " ";
            }
            r = r + "\n";
        }
        return r;
    }

    public int hashCode() {
        int h = 0;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                h = h + matrice[i][j] * (i * j);
            }
        }
        return h;
    }

    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Sudoku))
            return false;
        Sudoku s = (Sudoku) o;
        return s.hashCode() == this.hashCode();
    }

    private void inizializza() {
        inizializza(0, 3, 0, 3);
    }

    private void inizializza(int ri, int rf, int ci, int cf) { // un numero ogni sotto matrice
        Random ra = new Random();
        int r, c, v;
        do {
            do {
                r = ra.nextInt(rf);
            } while (!(r >= ri && r < rf));
            do {
                v = ra.nextInt(10);
            } while (!(v > 0));
            do {
                c = ra.nextInt(cf);
            } while (!(c >= ci && c < cf));
        } while (!(controllaCasella(r, c) && controllaRiga(r, v) && controllaColonna(c, v)
                && controllaSottoMatrice(r, c, v)));

        matrice[r][c] = v;

        // primo > secondo
        if (ri == 0 && rf == 3 && ci == 0 && cf == 3) {
            inizializza(ri, rf, ci + 3, cf + 3);
        } // secondo > terzo
        else if (ri == 0 && rf == 3 && ci == 3 && cf == 6) {
            inizializza(ri, rf, ci + 3, cf + 3);
        } // terzo>quarto
        else if (ri == 0 && rf == 3 && ci == 6 && cf == 9) {
            inizializza(ri + 3, rf + 3, 0, 3);
        } // quarto>quinto
        else if (ri == 3 && rf == 6 && ci == 0 && cf == 3) {
            inizializza(ri, rf, ci + 3, cf + 3);
        } // quinto>sesto
        else if (ri == 3 && rf == 6 && ci == 3 && cf == 6) {
            inizializza(ri, rf, ci + 3, cf + 3);
        } // sesto>settimo
        else if (ri == 3 && rf == 6 && ci == 6 && cf == 9) {
            inizializza(ri + 3, rf + 3, 0, 3);
        } // settimo>ottavo
        else if (ri == 6 && rf == 9 && ci == 0 && cf == 3) {
            inizializza(ri, rf, ci + 3, cf + 3);
        } // ottvao>nono
        else if (ri == 6 && rf == 9 && ci == 3 && cf == 6) {
            inizializza(ri, rf, ci + 3, cf + 3);
        } // finish
        else if (ri == 6 && rf == 9 && ci == 6 && cf == 9) {
            return;
        }
    }// inizializza il sudoku ponendo un numero in ogni sottomatrice

    private boolean controllaCasella(int riga, int colonna) {
        return matrice[riga][colonna] == 0;
    }

    private boolean controllaRiga(int riga, int v) {
        for (int i = 0; i < 9; i++) {
            if (matrice[riga][i] == v)
                return false;
        }
        return true;
    }

    private boolean controllaColonna(int colonna, int v) {
        for (int i = 0; i < 9; i++) {
            if (matrice[i][colonna] == v)
                return false;
        }
        return true;
    }

    private boolean controllaSottoMatrice(int ps, int s, int v) {
        // ps riga , s colonna
        if (ps >= 0 && ps <= 2 && s >= 0 && s <= 2) {// prima
            for (int i = 0; i <= 2; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 0 && ps <= 2 && s >= 3 && s <= 5) {// seconda
            for (int i = 0; i <= 2; i++) {
                for (int j = 3; j <= 5; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 0 && ps <= 2 && s >= 6 && s <= 8) {// terza
            for (int i = 0; i <= 2; i++) {
                for (int j = 6; j <= 8; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 3 && ps <= 5 && s >= 0 && s <= 2) {// quarta
            for (int i = 3; i <= 5; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 3 && ps <= 5 && s >= 3 && s <= 5) {// quinta
            for (int i = 3; i <= 5; i++) {
                for (int j = 3; j <= 5; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 3 && ps <= 5 && s >= 6 && s <= 8) {// sesta
            for (int i = 3; i <= 5; i++) {
                for (int j = 6; j <= 8; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 6 && ps <= 8 && s >= 0 && s <= 2) {// settima
            for (int i = 6; i <= 8; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 6 && ps <= 8 && s >= 3 && s <= 5) {// ottava
            for (int i = 6; i <= 8; i++) {
                for (int j = 3; j <= 5; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 6 && ps <= 8 && s >= 6 && s <= 8) {// nona
            for (int i = 6; i <= 8; i++) {
                for (int j = 6; j <= 8; j++) {
                    if (i != ps && j != s && matrice[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void imposta(int i, int j, int v) {
        if (controllaCasella(i, j) && controllaColonna(j, v) && controllaRiga(i, v) && controllaSottoMatrice(i, j, v)) {
            matrice[i][j] = v;
        }
    }

    private ArrayList<Integer> lScelte(Casella p) {
        ArrayList<Integer> l = new ArrayList<>();
        int r = p.getR();
        int c = p.getC();
        for (int i = 1; i < 10; i++) {
            if (controllaCasella(r, c) && controllaColonna(c, i) && controllaRiga(r, i)
                    && controllaSottoMatrice(r, c, i)) {
                l.add(i);
            }
        }
        return l;
    }

    private boolean assegnabile(Casella p, int v) {
        int r = p.getR();
        int c = p.getC();
        return controllaCasella(r, c) && controllaColonna(c, v) && controllaRiga(r, v)
                && controllaSottoMatrice(r, c, v);
    }

    private void assegna(Casella p, int i) {
        matrice[p.getR()][p.getC()] = i;
    }

    private void deassegna(Casella p, int i) {
        matrice[p.getR()][p.getC()] = 0;
    }

    private void scriviSoluzione(Casella p) {
        System.out.println(this.toString());
    }

    private boolean esisteSoluzione() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (matrice[i][j] == 0)
                    return false;
            }
        }
        return true;
    }

    private ArrayList<Casella> puntiScelta() {
        ArrayList<Casella> a = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                a.add(new Casella(i, j));
            }
        }
        return a;
    }

    private Casella prossimoPuntoDiScelta(ArrayList<Casella> a, Casella p) {
        int i = a.indexOf(p);
        return a.get(i + 1);
    }

    class Casella {
        int r;
        int c;

        public Casella(int r, int c) {
            this.r = r;
            this.c = c;
        }

        public int getR() {
            return r;
        }

        public int getC() {
            return c;
        }

        public String toString() {
            return "<" + r + "," + c + ">";
        }
    }

    private void tentativo(ArrayList<Casella> ps, Casella p) {
        ArrayList<Integer> scelte = lScelte(p);
        for (Integer i : scelte) {
            if (assegnabile(p, i))
                assegna(p, i);
            if (esisteSoluzione()) {
                System.out.println(this.toString() + "Ciao");
            } else {
                tentativo(ps, prossimoPuntoDiScelta(ps, p));
            }
            deassegna(p, i);
        }
    }

    public void risolvi() {
        tentativo(puntiScelta(), new Casella(0, 0));
    }

    public static void main(String[] args) {
        Sudoku s = new Sudoku();
        s.inizializza();
        System.out.println(s.toString());
        // System.out.println(s.puntiScelta().toString());
        s.risolvi();

    }
}
