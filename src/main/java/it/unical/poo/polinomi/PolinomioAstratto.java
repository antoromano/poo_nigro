package poo.polinomi;

import java.util.Iterator;

public abstract class PolinomioAstratto implements Polinomio {
    public String toString() {
        StringBuilder sb = new StringBuilder(300);
        Iterator<Monomio> it = this.iterator();
        boolean flag = true;
        while (it.hasNext()) {
            Monomio m = it.next();
            if (m.getCoeff() > 0 && !flag)
                sb.append("+");
            sb.append(m);
            if (flag)
                flag = !flag;
        }
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (!(o instanceof Polinomio))
            return false;
        if (this == o)
            return true;
        Polinomio p = (Polinomio) o;
        if (this.size() != p.size())
            return false;
        Iterator<Monomio> i1 = this.iterator();
        Iterator<Monomio> i2 = this.iterator();
        while (i1.hasNext()) {
            Monomio m1 = i1.next();
            Monomio m2 = i2.next();
            if (m1.getCoeff() != m2.getCoeff() || m1.getGrado() != m2.getGrado()) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        final int M = 33;
        int h = 0;
        for (Monomio m : this) {
            h = h * M + String.valueOf(m.getCoeff()).hashCode() + String.valueOf(m.getGrado()).hashCode();
        }
        return h;
    }
}
