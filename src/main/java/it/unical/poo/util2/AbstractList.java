package poo.util2;

import java.util.Iterator;
import java.lang.StringBuilder;

public abstract class AbstractList<T> implements List<T> {
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<T> it = this.iterator();
        T x;
        while (it.hasNext()) {
            x = it.next();
            sb.append(x.toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
