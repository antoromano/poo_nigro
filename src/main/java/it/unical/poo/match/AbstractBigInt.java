package poo.match;

import java.util.Collection;
import java.util.Iterator;

public abstract class AbstractBigInt implements BigInt {
    Collection<Integer> lista;

    public String toString() {
        String r = "";
        Iterator<Integer> it = this.iterator();
        while (it.hasNext()) {
            r = r + it.next().toString();
        }
        return r;
    }

    public int hashCode() {
        int h = 0;
        Iterator<Integer> it = this.iterator();
        while (it.hasNext()) {
            h = h + it.next();
            h = h / 33;
            h = h * 2;
        }
        return h;
    }

    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof BigInt))
            return false;
        BigInt a = (BigInt) o;
        if (a.length() != this.length())
            return false;
        Iterator<Integer> it = this.iterator();
        Iterator<Integer> it2 = a.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!(it.next().equals(it2.next()))) {
                return false;
            }
        }
        return true;
    }
}
