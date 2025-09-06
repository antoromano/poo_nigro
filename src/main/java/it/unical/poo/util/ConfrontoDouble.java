package poo.util;

public class ConfrontoDouble {

    static double ep = 1E-14;
    double x, y;

    public static boolean confronto(double x, double y) {
        if (Math.abs(x - y) / Math.max(Math.abs(x), Math.abs(y)) <= ep) {
            return true;
        } else
            return false;
    }
}
