package poo.gestioneLista;

import java.util.Iterator;

public class ListaConcatenata<T> extends ListaAstratta<Nominativo> {

    private class Nodo<E> {
        Nodo<E> next;
        E info;
    }

    private Nodo<Nominativo> first = null;
    private Nodo<Nominativo> last = null;
    private int size;

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void clear() {
        first = null;
        last = null;
        size = 0;
    }

    @Override
    public Iterator<Nominativo> iterator() {
        return new IteratoreLN();
    }

    private class IteratoreLN implements Iterator<Nominativo> {
        Nodo<Nominativo> pre = null;
        Nodo<Nominativo> cor = first;

        @Override
        public boolean hasNext() {
            return !(cor == null);
        }

        @Override
        public Nominativo next() {
            pre = cor;
            cor = cor.next;
            return pre.info;
        }

        public void remove() {
            if (cor == first) {
                return;
            } else if (pre == first && cor == first.next) {
                cor = pre;
                pre = null;
                first = cor;
            } else if (pre == last && cor == null) {

            }

        }
    }

    @Override
    public void add(Nominativo n) {
        size++;
        Nodo<Nominativo> nuovo = new Nodo<>();
        nuovo.info = n;
        if (first == null) {
            first = nuovo;
            last = nuovo;
            return;
        } else if (first != null && first.next == null) {
            last = nuovo;
            first.next = last;
        } else {
            last.next = nuovo;
            last = nuovo;
        }
    }

}
