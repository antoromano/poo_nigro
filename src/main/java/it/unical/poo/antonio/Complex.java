package poo.antonio;

public class Complex { // esempio z = 4+5i re=4 im=5

    int num;
    int den;

    public Complex(int n, int d) throws DenominatoreNullo {
        try {
            this.num = n;
            if (d == 0) {
                throw new DenominatoreNullo();
            } else {
                this.den = d;
            }
        } catch (DenominatoreNullo nu) {
        }

    }

    private class DenominatoreNullo extends Exception {
        DenominatoreNullo() {
            System.out.println("Denominatore nullo");
        }
    }

    public String toString() {
        return num + "/" + den;
    }

    public static void main(String[] args) throws DenominatoreNullo {

        Complex c = new Complex(3, 0);
        System.out.println(c.toString());

    }
}
