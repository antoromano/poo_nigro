package poo.recursion;

public final class Recursion {
    private Recursion() {
    }

    public static boolean palondoma(String s) {
        if (s.length() <= 1)
            return true;
        if (s.charAt(0) != s.charAt(s.length() - 1))
            return false;
        return palondoma(s.substring(1, s.length() - 1));
    }

    public static boolean palindromaIte(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

    public static int scriviInverso(int n) {
        if (n < 0)
            throw new IllegalArgumentException();
        inverti(n);
        return 0;
    }// scrivi in output il numero n specchiato;versione ricorsiva;

    private static void inverti(int n) {
        if (n < 10)
            System.out.println(n);
        else {
            System.out.print(n % 10);
            inverti(n / 10);
        }
    }

    public static int scriviInversoIte(int n) {
        int r = 0;

        return r;
    }// scrivi in output il numero n specchiato;versione iterativa

    public static int max(int[] v) {
        if (v == null || v.length == 0)
            throw new IllegalArgumentException();
        return max(v, 0, v.length - 1);
    }

    private static int max(int[] v, int inf, int sup) {
        if (inf == sup)
            return v[inf];
        int med = (inf + sup) / 2;
        int m1 = max(v, inf, med);
        int m2 = max(v, med + 1, sup);
        if (m1 > m2)
            return m1;
        return m2;
    }

    public static int ricercaBinaria(int[] v) {
        return 0; // esercizio con v supposto ordinato per valori crescenti
    }

    public static void main(String[] args) {
        System.out.println(2589);
    }
}
