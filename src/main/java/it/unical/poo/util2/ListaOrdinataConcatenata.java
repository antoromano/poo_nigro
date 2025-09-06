package poo.util2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaOrdinataConcatenata<T extends Comparable<? super T>> extends CollezioneOrdinataAstratta<T> {

    private static class Nodo<E> {
        E info;
        Nodo<E> next;
    }

    private Nodo<T> first = null, last = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public void add(T elem) {
        Nodo<T> nuovo = new Nodo<T>();
        nuovo.info = elem;
        nuovo.next = null;

        if (first == null || first.info.compareTo(elem) >= 0) {
            nuovo.next = first;
            if (first == null)
                last = nuovo;
            first = nuovo;
        } else if (last.info.compareTo(elem) <= 0) {
            nuovo.next = null;
            last.next = nuovo;
            last = nuovo;
        } else {
            Nodo<T> cor = first.next, pre = first;
            while (cor != null && cor.info.compareTo(elem) < 0) {
                pre = cor;
                cor = cor.next;
            }
            nuovo.next = cor;
            pre.next = nuovo;
        }
        size++;
    }

    public Iterator<T> iterator() {
        return new Iteratore();
    }

    private class Iteratore implements Iterator<T> {
        private Nodo<T> cor = null, pre = null;

        public boolean hasNext() {
            if (cor == null)
                return first != null;
            return cor.next != null;
        }

        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();
            if (cor == null)
                cor = first;
            else {
                pre = cor;
                cor = cor.next;
            }
            return cor.info;
        }

        public void remove() {
            if (pre == cor)
                throw new IllegalStateException();
            if (cor == first) {
                first = first.next;
                if (first == null)
                    last = null;
            } else if (cor == last) {
                last = pre;
                last.next = null;
            } else {
                pre.next = cor.next;
            }
            cor = pre;
            size--;
        }
    }

}
