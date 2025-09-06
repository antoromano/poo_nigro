package poo.esami;

import java.util.Iterator;

public abstract class InsiemeAstratto<T> implements Insieme<T> {// non ordinato di default
    public String toString() {
        Iterator<T> it = this.iterator();
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        while (it.hasNext()) {
            sb.append(it.next().toString() + " ");
        }
        sb.append("]");
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof SortedSet))
            return false;
        Insieme<T> s = (Insieme<T>) o;
        Iterator<T> it2 = s.iterator();
        while (it2.hasNext()) {
            T x = it2.next();
            Iterator<T> it = this.iterator();
            while (it.hasNext()) {
                T y = it.next();
                if (x.equals(y)) {
                    break;
                }
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int h = 0;
        int c = 0;
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T x = it.next();
            h = h + c * x.hashCode();
            c++;
        }
        return h;
    }
}
