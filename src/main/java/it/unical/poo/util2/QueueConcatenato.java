package poo.util2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class QueueConcatenato<T> extends QueueAstratto<T> {

    private class Nodo<E> {
        T info;
        Nodo<E> next;
    }

    private Nodo<T> first = null;
    private Nodo<T> last = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public void clear() {
        last = null;
        size = 0;
        first = null;
    }

    @Override
    public void offer(T x) {
        Nodo<T> nuovo = new Nodo<T>();
        nuovo.info = x;
        if (first == null) {
            nuovo.next = null;
            first = nuovo;
            last = nuovo;
        } else {
            nuovo.next = first;
            first = nuovo;
        }
        size++;
    }// aggiungi in coda

    @Override
    public boolean isFull() {
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return new QueueIterator();
    }

    private class QueueIterator implements Iterator<T> {
        private Nodo<T> pre = null, cor = null;

        public boolean hasNext() {
            if (cor == null) {
                return first != null;
            }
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
            if (cor == first)
                first = first.next;
            else {
                pre.next = cor.next;
            }
            size--;
            cor = pre;

        }
    }

    public static void main(String[] args) {
        QueueConcatenato<Integer> lista = new QueueConcatenato<Integer>();
        lista.offer(1);
        lista.offer(3);
        lista.offer(7);
        lista.offer(3);
        System.out.println(lista.toString());
        System.out.println(lista.remove());
        System.out.println(lista.toString());
    }
}
