package poo.util2;

import java.util.Iterator;

public abstract class CollezioneOrdinataAstratta<T extends Comparable<? super T>> implements CollezioneOrdinata<T> {
    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof CollezioneOrdinata))
            return false;
        CollezioneOrdinata<T> c = (CollezioneOrdinata<T>) o;
        Iterator<T> it1 = this.iterator(), it2 = c.iterator();
        if (c.size() != this.size())
            return false;
        while (it1.hasNext()) {
            T e1 = it1.next();
            T e2 = it2.next();
            if (!e1.equals(e2))
                return false;
        }
        return true;
    }

    public int hashCode() {
        int p = 43, h = 0;
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            h = h * p + it.next().hashCode();
        }
        return h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("[");
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext())
                sb.append(".");
        }
        sb.append("]");
        return sb.toString();
    }
}
