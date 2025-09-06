package poo.esempi;

import poo.polinomi.Monomio;
import poo.polinomi.Polinomio;
import poo.polinomi.PolinomioLL;

public class TestPoli {
    public static void main(String... args) {
        Polinomio p = new PolinomioLL();
        p.add(new Monomio(-3, 0));
        p.add(new Monomio(4, 2));
        p.add(new Monomio(-7, 5));
        p.add(new Monomio(-8, 2));
        p.add(new Monomio(3, 5));
        p.add(new Monomio(0, 8));
        System.out.println(p.toString());
        Monomio m = new Monomio(3, 2);
        p = p.mul(m);
        System.out.println(p.toString());

    }
}
