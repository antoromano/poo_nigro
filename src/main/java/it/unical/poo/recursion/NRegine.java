package poo.recursion;

public class NRegine {
    // punti di scelta : tutte le righe da 0 a n-1 (r)
    // scelte : tutte le colonne da 0 a n-1 (c)

    private boolean[][] board;
    private int n, nrSol;

    public NRegine(int n) {
        if (n < 4)
            throw new IllegalArgumentException();
        board = new boolean[n][n]; // inizializzata a false di default di java
        this.n = n;
    }// costruttore

    private boolean assegnabile(int r, int c) {// è assegnabile una regina in board[r][c]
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

    private void assegna(int r, int c) {
        board[r][c] = true;
    }// assegna

    private void deassegna(int r, int c) {
        board[r][c] = false;
    }// deassegna

    private void scriviSoluzione() {
        nrSol++;
        System.out.print(nrSol + ": ");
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

    private void collocaRegina(int row) {
        for (int col = 0; col < n; col++) {
            if (assegnabile(row, col)) {
                assegna(row, col);
                if (row == n - 1) {
                    scriviSoluzione();
                } else {
                    collocaRegina(row + 1);
                }
                deassegna(row, col);
            }
        }
    }

    public void risolvi() {
        collocaRegina(0);
    }// risolvi

    public static void main(String[] args) {
        NRegine nn = new NRegine(8);
        nn.risolvi();
    }

}// Nregine
