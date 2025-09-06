package poo.backtracking;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class nRegine extends BackTracking<Integer, Integer> {

    private boolean[][] board;
    private int n, nSol = 0;

    @Override
    protected boolean assegnabile(Integer r, Integer c) {
        for (int i = 0; i < n; i++) {// controllo la colonna
            if (i != r) {
                if (board[i][c] == true)
                    return false;
            }
        }
        for (int i = 0; i < n; i++) {// controllo la riga
            if (i != c) {
                if (board[r][i] == true)
                    return false;
            }
        }
        int i = r - 1;
        int j = c - 1;
        o: while (i >= 0 && j >= 0) {
            if (board[i][j] == true)
                return false;
            i--;
            j--;
            continue o;
        } // controllo diagonale nord-sx

        i = r + 1;
        j = c + 1;
        cc: while (i < n && j < n) {
            if (board[i][j] == true)
                return false;
            i++;
            j++;
            continue cc;
        } // controllo diagonale sud-dx

        i = r - 1;
        j = c + 1;
        ccc: while (i >= 0 && j < n) {
            if (board[i][j] == true)
                return false;
            i--;
            j++;
            continue ccc;
        }

        i = r + 1;
        j = c - 1;
        cccc: while (i < n && j >= 0) {
            if (board[i][j] == true)
                return false;
            i++;
            j--;
            continue cccc;
        }
        return true;
    }// assegnabile

    @Override
    protected void assegna(Integer ps, Integer s) {
        board[ps][s] = true;
    }

    @Override
    protected void deassegna(Integer ps, Integer s) {
        board[ps][s] = false;
    }

    @Override
    protected void scriviSoluzione(Integer p) {
        nSol++;
        System.out.print(nSol + ": ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == true) {
                    System.out.print("<" + i + "," + j + ">  ");
                    break;
                }
            }
        }
        System.out.println();
    }

    @Override
    protected List<Integer> puntiDiScelta() {
        ArrayList<Integer> ps = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ps.add(i);
        }
        return ps;
    }

    @Override
    protected Collection<Integer> scelte(Integer p) {
        ArrayList<Integer> s = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            s.add(i);
        }
        return s;
    }

    @Override
    protected void risolvi() {
        tentativo(puntiDiScelta(), 0);
    }

}
