package poo.esami;

import java.util.Iterator;

public abstract class SortedSetAstratto<T> implements SortedSet<T> {

    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof SortedSet))
            return false;
        SortedSet<T> s = (SortedSet<T>) o;
        Iterator<T> it = this.iterator();
        Iterator<T> it2 = s.iterator();
        while (it.hasNext()) {
            T x = it.next(), y = it2.next();
            if (!(x.equals(y)))
                return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = this.iterator();
        sb.append("[");
        while (it.hasNext()) {
            sb.append(it.next().toString() + ",");
        }
        sb.append("]");
        return sb.toString();
    }

    public int hashCode() {
        int h = 0;
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            h = h + it.next().hashCode();
        }
        return h;
    }
}
