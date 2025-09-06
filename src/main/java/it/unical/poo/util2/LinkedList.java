package poo.util2;

import java.util.Iterator;
import java.util.ListIterator;

public class LinkedList<T> extends AbstractList<T> {
    private static class Nodo<E> {
        E info;
        Nodo<E> next, prior;
    }

    private Nodo<T> first = null;
    private Nodo<T> last = null;
    private int size = 0;

    public int size() {
        return size;
    }

    public void clear() {
        first = null;
        last = null;
        size = 0;
    }

    /*
     * public void addFirst(T e) { Nodo<T> n = new Nodo<>(); n.info = e; n.next =
     * first; if (first != null) first.prior = n; else { last = n; } first = n;
     * size++; }
     * 
     * /* public void addLast(T x) { Nodo<T> n = new Nodo<>(); n.info = x; if (first
     * == null) first = n; else { last.next = n; n.prior = last; n.next = null; }
     * size++; }
     */
    /*
     * public T removeFirst() { if (first == null) throw new
     * NoSuchElementException(); T x = first.info; first = first.next; if (first !=
     * null) first.prior = null; else last = null; size--; return x; }
     */
    // implementare qui getFirst,getLast,removeLast utilizzando i puntatori;

    public Iterator<T> iterator() {
        return new ListIteratore();
    }

    public ListIterator<T> listIterator() {
        ListIteratore it = new ListIteratore();
        return it;
    }

    public ListIterator<T> listIterator(int n) {
        ListIteratore it = new ListIteratore(n);
        return it;
    }

    public static void main(String[] args) {
        LinkedList<Integer> lista = new LinkedList<Integer>();
        lista.addFirst(2);
        System.out.println(lista.toString());
        System.out.println(lista.size);
        lista.addLast(1);
        System.out.println(lista.toString());
        System.out.println(lista.size);
        lista.addLast(3);
        System.out.println(lista.toString());
        System.out.println(lista.size);

        // List.sort(lista, (i1, i2) -> {return i1 - i2;});
        System.out.println(lista.toString());
    }

    private class ListIteratore implements ListIterator<T> {
        private Nodo<T> cor = null, pre = null;

        public ListIteratore() {
            cor = first;
            pre = null;
        }

        public ListIteratore(int n) {
            if (n < 0 || n > size)
                throw new IllegalArgumentException();
            pre = null;
            cor = first;
            for (int i = 0; i < n; i++) {
                pre = cor;
                cor = cor.next;
            }
        }

        @Override
        public boolean hasNext() {
            return !(cor == null);
        }

        @Override
        public T next() {
            if (cor == null) {
                return null;
            }
            T r = cor.info;
            pre = cor;
            cor = cor.next;
            return r;
        }

        @Override
        public boolean hasPrevious() {
            return !(pre == null);
        }

        @Override
        public T previous() {
            if (pre == null) {
                return null;
            }
            T r = pre.info;
            cor = pre;
            pre = pre.prior;
            return r;
        }

        @Override
        public int nextIndex() {
            if (pre == null && cor != null) {
                return 1;
            }
            if (cor == null && pre != null)
                throw new IllegalStateException("Lista finita");
            int r = 0;
            while (pre != null) {
                r++;
                cor = pre;
                pre = pre.prior;
            }
            for (int i = 0; i <= r; i++) {
                pre = cor;
                cor = cor.next;
            }
            return r;
        }

        @Override
        public int previousIndex() {
            if (pre == null && cor != null)
                throw new IllegalStateException("Lista finita");
            if (cor == null && pre != null) {
                return size - 1;
            }
            int r = 0;
            while (pre != null) {
                r++;
                cor = pre;
                pre = pre.prior;
            }
            for (int i = 0; i <= r; i++) {
                pre = cor;
                cor = cor.next;
            }
            return r - 1;
        }

        @Override
        public void remove() {
            size--;
            if (pre == null && cor != null) {
                return;
            }
            if (pre != null && cor == null) {
                pre = pre.prior;
                if (pre != null) {
                    pre.next = cor;
                    last = pre;
                    if (pre.prior == null) {
                        first = pre;
                        return;
                    }
                } else {
                    first = pre;
                    last = cor;
                }
            }
            if (pre == null && cor == null) {
                return;
            }
            if (pre != null && cor != null) {
                pre = pre.prior;
                cor.prior = pre;
                if (pre == null) {
                    first = cor;
                } else if (cor == null) {
                    last = pre;
                }
            }
        }

        @Override
        public void set(T e) {
            if (cor != null) {
                cor.info = e;
            }
        }

        @Override
        public void add(T e) {
            Nodo<T> n = new Nodo<>();
            n.info = e;
            size++;
            if (pre == null && cor != null) {
                n.next = cor;
                cor.prior = n;
                n.prior = null;
                cor = n;
                first = n;
                return;
            }
            if (pre != null && cor == null) {
                pre.next = n;
                n.prior = pre;
                n.next = null;
                pre = n;
                last = n;
                return;
            }
            if (pre == null && cor == null) {
                n.next = cor;
                n.prior = pre;
                cor = n;
                pre = null;
                last = n;
                first = n;
                return;
            }
            if (pre != null && cor != null) {
                n.prior = pre;
                n.next = cor;
                pre.next = n;
                cor.prior = n;
                pre = n;
                return;
            }
            if (n.next == first)
                first = n;
            if (n.prior == last)
                last = n;

        }// aggiungi
    }
}// LinkedList
