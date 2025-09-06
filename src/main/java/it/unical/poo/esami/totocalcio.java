package poo.esami;

import java.util.ArrayList;
import java.util.Arrays;

public class totocalcio {
    char[][] sistema;

    public totocalcio() {
        sistema = new char[13][3];
    }

    public totocalcio(char[][] s) {
        sistema = s;
    }

    public String toString() {
        String r = "";
        for (int i = 0; i < 13; i++) {
            r = r + Arrays.toString(sistema[i]) + "\n";
        }
        return r;
    }

    private ArrayList<Character> sFattibili(int riga) {
        if (riga >= 12)
            return null;
        ArrayList<Character> n = new ArrayList<>();
        for (int i = 0; i < sistema[riga].length; i++) {
            n.add(sistema[riga][i]);
        }
        if (n.size() == 0)
            return null;
        return n;
    }// FATTA

    private void assegna(char[] s, char c, int r) {
        s[r] = c;
    }// FATTO

    private boolean esisteSoluzione(char[] s, int r) {
        if (s.length < 13 || r < 13)
            return false;
        if (s.length == 13 || r == 13)
            return true;
        for (char c : s) {
            if (c != '1' && c != '2' && c != 'X') {
                return false;
            }
        }
        return true;
    }// FATTA

    private String scriviSoluzione(char[] s) {
        String r = "";
        for (char c : s) {
            r = r + c;
        }
        return r;
    }// FATTA

    private void deassegna(char c, char[] s) {
        for (int i = s.length - 1; i >= 0; i--) {
            if (s[i] == c) {
                s[i] = ' ';
                return;
            }
        }
    }// fatto

    private void sviluppa(char[] sFatte, int att) {
        ArrayList<Character> sFattibili = sFattibili(att);
        if (sFattibili == null) {
            String s = scriviSoluzione(sFatte);
            System.out.println(s);
            return;
        }
        for (char scelta : sFattibili) {
            assegna(sFatte, scelta, att);
            if (esisteSoluzione(sFatte, att)) {
                String s = scriviSoluzione(sFatte);
                System.out.println(s);
            } else {
                sviluppa(sFatte, att + 1);
            }
        }
    }

    public void risolvi() {
        char[] r = new char[13];
        sviluppa(r, 0);
    }

    public static void main(String[] args) {
        char[][] sistema = { { '1' }, { '2', '1' }, { 'X' }, { '1', '2', 'X' }, { 'X', '2' }, { '2' }, { '1' },
                { '1', '2', 'X' }, { 'X' }, { '2' }, { '1', 'X' }, { '2' }, { '1' } };

        char[][] sistema2 = { { '1', '2' }, { '1' }, { '1' }, { '1' }, { '1' }, { '1' }, { '1' }, { '1' }, { '1' },
                { '1' }, { '1' }, { '1' }, { '1' } };
        totocalcio t = new totocalcio(sistema2);
        System.out.println(t.toString());
        t.risolvi();
    }
}
