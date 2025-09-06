package poo.backtracking;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

public class Sudokuu {

    private int[][] board;
    private int nSol = 0;

    public Sudokuu() {
        board = new int[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                board[i][j] = 0;
            }
        }
    }

    public void imposta(Integer ps, Integer s, Integer v) {
        if (assegnabile(ps, s, v)) {
            assegna(ps, s, v);
        } else {
            throw new IllegalArgumentException("Non è impostabile il valore " + v + "in :" + ps + "," + s);
        }
    }

    protected boolean assegnabile(Integer ps, Integer s, Integer v) {
        return controllaRiga(ps, v) && controllaColonna(s, v) && controllaSottoMatrice(ps, s, v);
    }

    private boolean controllaRiga(Integer ps, Integer v) {
        for (int i = 0; i < 9; i++) {
            if (board[ps][i] == v)
                return false;
        }
        return true;
    }

    private boolean controllaColonna(Integer s, Integer v) {
        for (int i = 0; i < 9; i++) {
            if (board[i][s] == v)
                return false;
        }
        return true;
    }

    private boolean controllaSottoMatrice(Integer ps, Integer s, Integer v) {

        if (ps >= 0 && ps <= 2 && s >= 0 && s <= 2) {// prima
            for (int i = 0; i <= 2; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 0 && ps <= 2 && s >= 3 && s <= 5) {// seconda
            for (int i = 0; i <= 2; i++) {
                for (int j = 3; j <= 5; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 0 && ps <= 2 && s >= 6 && s <= 8) {// terza
            for (int i = 0; i <= 2; i++) {
                for (int j = 6; j <= 8; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 3 && ps <= 5 && s >= 0 && s <= 2) {// quarta
            for (int i = 3; i <= 5; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 3 && ps <= 5 && s >= 3 && s <= 5) {// quinta
            for (int i = 3; i <= 5; i++) {
                for (int j = 3; j <= 5; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 3 && ps <= 5 && s >= 6 && s <= 8) {// sesta
            for (int i = 3; i <= 5; i++) {
                for (int j = 6; j <= 8; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 6 && ps <= 8 && s >= 0 && s <= 2) {// settima
            for (int i = 6; i <= 8; i++) {
                for (int j = 0; j <= 2; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 6 && ps <= 8 && s >= 3 && s <= 5) {// ottava
            for (int i = 6; i <= 8; i++) {
                for (int j = 3; j <= 5; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        if (ps >= 6 && ps <= 8 && s >= 6 && s <= 8) {// nona
            for (int i = 6; i <= 8; i++) {
                for (int j = 6; j <= 8; j++) {
                    if (i != ps && j != s && board[i][j] == v) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    protected void assegna(Integer ps, Integer s, Integer v) {
        board[ps][s] = v;
    }

    protected void deassegna(Integer ps, Integer s) {
        board[ps][s] = 0;
    }

    protected void scriviSoluzione(Integer ps) {
        nSol++;
        System.out.print("Numero Soluzione: " + nSol);
        for (int i = 0; i < 9; i++) {
            System.out.println("[");
            for (int j = 0; j < 9; j++) {
                System.out.print(board[i][j] + ",");
            }
            System.out.print("]");
        }
    }

    protected List<Integer> puntiDiScelta() {
        List<Integer> ps = new ArrayList<Integer>();
        for (int i = 0; i < 9; i++) {
            ps.add(i);
        }
        return ps;
    }

    protected Collection<Integer> scelte(Integer p) {
        List<Integer> s = new ArrayList<Integer>();
        for (int i = 0; i < 9; i++) {
            s.add(i);
        }
        return s;
    }

    public void risolvi() {
        tentativo(puntiDiScelta(), 0);
    }

    protected boolean ultimaSoluzione(Integer ps) {
        if (ps == 9)
            return true;
        return false;
    }

    protected boolean esisteSoluzione(Integer ps) {
        if (ps < 9)
            return false;
        return true;
    }

    private Integer prossimoPuntoDiScelta(List<Integer> ps, Integer p) {
        if (esisteSoluzione(p))
            throw new NoSuchElementException();
        int i = ps.indexOf(p);
        return ps.get(i + 1);
    }

    protected void tentativo(List<Integer> ps, Integer p) {
        Collection<Integer> sa = scelte(p);
        for (Integer s : sa) {
            if (ultimaSoluzione(p))
                break;
            for (int i = 0; i < 9; i++) {
                if (assegnabile(p, s, i)) {
                    assegna(p, s, i);
                    break;
                }
            }
            if (esisteSoluzione(p))
                scriviSoluzione(p);
            else {
                tentativo(ps, prossimoPuntoDiScelta(ps, p));
            }
            deassegna(p, s);
        }
    }

    public static void main(String[] args) {

        Sudokuu s = new Sudokuu();
        s.assegna(4, 4, 5);
        s.risolvi();
    }
}
