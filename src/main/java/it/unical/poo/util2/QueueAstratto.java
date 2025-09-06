package poo.util2;

import java.lang.StringBuilder;
import java.util.Iterator;

public abstract class QueueAstratto<T> implements Queue<T> {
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
