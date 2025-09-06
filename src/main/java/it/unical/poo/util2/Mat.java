package poo.util2;

public class Mat {
    public static int potenza(int a, int n) {
        if (n < 0)
            throw new IllegalArgumentException();
        return pot(a, n);
    }

    private static int pot(int a, int n) {
        if (n == 0)
            return 1;
        return a * pot(a, n - 1);
    }

    private static int potLog(int a, int n) {
        if (n == 0)
            return 1;
        if (n == 1)
            return a;
        int p = potLog(a, n / 2);
        p = p * p;
        if (n % 2 == 0)
            return p;
        return p * a;
    }
}
