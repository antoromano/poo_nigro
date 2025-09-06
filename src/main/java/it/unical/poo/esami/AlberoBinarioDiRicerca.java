package poo.esami;

public class AlberoBinarioDiRicerca<T extends Comparable<? super T>> {
    private class Nodo<E> {
        Nodo<E> dx, sx;
        E info;
    }

    private Nodo<T> radice = null;
    private int size = 0;

    public void clear() {
        radice = null;
    }

    public void add(T nuovo) {
        radice = add(radice, nuovo);
        size++;
    }

    private Nodo<T> add(Nodo<T> r, T nuovo) {
        Nodo<T> n = new Nodo<>();
        n.info = nuovo;
        if (r == null) {
            r = n;
            return n;
        }
        if (r.info.compareTo(nuovo) > 0) {
            r.dx = add(r.dx, nuovo);
            return r;
        } else {
            r.sx = add(r.sx, nuovo);
            return r;
        }
    }

    public T remove(T elem) {
        radice = remove(radice, elem);
        size--;
        return elem;
    }

    private Nodo<T> remove(Nodo<T> r, T elem) {
        if (r == null)
            return r;
        if (elem.compareTo(r.info) > 0) {
            r.dx = remove(r.dx, elem);
            return radice;
        }
        if (elem.compareTo(r.info) < 0) {
            r.sx = remove(r.sx, elem);
            return radice;
        }

        if (elem.compareTo(r.info) == 0) {
            if (r.sx == null && r.dx == null) {
                return null;
            }
            if (r.sx == null && r.dx != null) {
                return r.dx;
            }
            if (r.sx != null && r.dx == null) {
                return r.sx;
            }
            if (r.sx != null && r.dx != null) {

                // to do
            }
        }
        return null; // togliere
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        toString(sb, radice);
        sb.append("]");
        return sb.toString();
    }

    private void toString(StringBuilder sui, Nodo<T> r) {
        if (r == null)
            return;
        toString(sui, r.dx);
        sui.append(r.info);
        sui.append(",");
        toString(sui, r.sx);
    }

    public static void main(String[] args) {

        AlberoBinarioDiRicerca<Integer> albero = new AlberoBinarioDiRicerca<>();
        albero.add(1);
        albero.add(2);
        albero.add(0);
        albero.add(1);
        System.out.println(albero.toString());
    }

}
