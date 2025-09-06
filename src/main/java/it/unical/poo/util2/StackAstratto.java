package poo.util2;

import java.util.Iterator;

public abstract class StackAstratto<T> implements Stack<T> {

    public String toString() {
        Iterator<T> it = this.iterator();
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext())
                sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (!(o instanceof Vector))
            return false;
        if (o == this)
            return true;
        Stack<T> v = (Stack<T>) o;
        if (this.size() != v.size()) {
            return false;
        }
        Iterator<T> it = this.iterator();
        Iterator<T> itt = v.iterator();
        T x, y;
        while (it.hasNext() && itt.hasNext()) {
            x = it.next();
            y = it.next();
            if (x != y)
                return false;
        }
        return true;
    }

}
