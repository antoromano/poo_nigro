package poo.util2;

import java.util.Iterator;

public class ABR<T extends Comparable<? super T>> implements CollezioneOrdinata<T> {

    private static class Nodo<E> {
        E info;
        Nodo<E> fS, fD;
    }

    private Nodo<T> radice = null;
    private int size = 0;

    public int size() {
        return size(radice);
    }

    private int size(Nodo<T> radice) {
        if (radice == null)
            return 0;
        return 1 + size(radice.fS) + size(radice.fD);
    }

    public void clear() {
        radice = null;
    }

    public boolean contains(T x) {
        return contains(radice, x);
    }

    private boolean contains(Nodo<T> radice, T e) {
        if (radice == null)
            return false;
        if (radice.info.equals(e))
            return true;
        if (radice.info.compareTo(e) > 0)
            return contains(radice.fS, e);
        return contains(radice.fD, e);
    }

    public T get(T x) {
        return get(radice, x);
    }

    private T get(Nodo<T> radice, T e) {
        if (radice == null)
            return null;
        if (radice.info.equals(e))
            return radice.info;
        if (radice.info.compareTo(e) > 0)
            return get(radice.fS, e);
        return get(radice.fD, e);
    }

    public Nodo<T> max(Nodo<T> r) {
        if (r == null) {
            return null;
        }
        if (r.fD == null) {
            return r;
        } else {
            return Max(r);
        }
    }

    private Nodo<T> Max(Nodo<T> r) {
        r = r.fD;
        return max(r);
    }

    public Nodo<T> min(Nodo<T> r) {
        if (r == null) {
            return null;
        }
        if (r.fS == null) {
            return r;
        } else {
            return Min(r);
        }
    }

    private Nodo<T> Min(Nodo<T> r) {
        r = r.fS;
        return min(r);
    }

    public void remove(T x) {
        radice = remove(radice, x);
        size--;
    }

    private Nodo<T> remove(Nodo<T> radice, T x) {
        if (radice == null)
            return null;
        if (radice.info.compareTo(x) > 0) {
            radice.fS = remove(radice.fS, x);
            return radice;
        }
        if (radice.info.compareTo(x) < 0) {
            radice.fD = remove(radice.fD, x);
            return radice;
        }
        if (radice.fS == null && radice.fD == null) {
            return null;
        }
        if (radice.fS == null) {
            return radice.fD;
        }
        if (radice.fD == null) {
            return radice.fS;
        }
        // radice con entrambi i figli
        if (radice.fD.fS == null) {
            radice.info = radice.fD.info;
            radice.fD = radice.fD.fD;
            return radice;
        }
        // 2 sottocaso più generale
        Nodo<T> padre = radice.fD;
        Nodo<T> figlio = padre.fS;
        while (figlio.fS != null) {
            padre = figlio;
            figlio = figlio.fS;
        }
        // figlio punta alla vittima -- promozione
        radice.info = figlio.info;
        // eliminare il nodo figlio,cha al più ha solo un figlio
        padre.fS = figlio.fD;
        return radice;
    }

    public void add(T x) {
        radice = add(radice, x);
        size++;
    }

    private Nodo<T> add(Nodo<T> radice, T x) {
        Nodo<T> nuovo = new Nodo<>();
        nuovo.info = x;
        if (radice == null) {// albero vuoto
            radice = nuovo;
            return nuovo;
        }
        if (radice.info.compareTo(x) > 0) {
            radice.fS = add(radice.fS, x);
            return radice;
        }
        radice.fD = add(radice.fD, x);
        return radice;
    }

    public void inOrder(List<T> lis) {// visita simmetrica
        inOrder(radice, lis);
    }

    private void inOrder(Nodo<T> radice, List<T> lista) {
        if (radice != null) {
            inOrder(radice.fS, lista);
            lista.addLast(radice.info);
            inOrder(radice.fD, lista);
        }
    }

    public void preOrder(List<T> lis) {// visita anticipata
        preOrder(radice, lis);
    }

    private void preOrder(Nodo<T> radice, List<T> lista) {
        if (radice != null) {
            lista.addLast(radice.info);
            preOrder(radice.fS, lista);
            preOrder(radice.fD, lista);
        }
    }

    public void postOrder(List<T> lista) {// visita posticipata
        postOrder(radice, lista);
    }

    private void postOrder(Nodo<T> radice, List<T> lista) {
        if (radice != null) {
            postOrder(radice.fS, lista);
            postOrder(radice.fD, lista);
            lista.addLast(radice.info);
        }
    }

    @Override
    public boolean isEmpty() {
        return CollezioneOrdinata.super.isEmpty();
    }

    @Override
    public boolean isFull() {
        return CollezioneOrdinata.super.isFull();
    }

    @Override
    public Iterator<T> iterator() {
        return new ABRIteratorST();
    }

    private class ABRIteratorST implements Iterator<T> {

        @Override
        public boolean hasNext() {
            // TODO Auto-generated method stub
            return false;
        }

        @Override
        public T next() {
            // TODO Auto-generated method stub
            return null;
        }

        public void remove() {

        }

    }

    private class ABRIterator implements Iterator<T> {
        private LinkedList<T> l = new LinkedList<>();
        private Iterator<T> it = null;
        private T cor;

        public ABRIterator() {
            inOrder(l);
            it = l.iterator();
        }

        public boolean hasNext() {
            return it.hasNext();
        }

        public T next() {
            cor = it.next();
            return cor;
        }

        public void remove() {
            it.remove();
            ABR.this.remove(cor);
            cor = null;
        }

    }

    @SuppressWarnings("unchecked")
    public boolean equals(Object x) {
        if (!(x instanceof ABR))
            return false;
        if (x == this)
            return true;
        ABR<T> abr = (ABR<T>) x;
        return equals(this.radice, abr.radice);
    }

    private boolean equals(Nodo<T> r1, Nodo<T> r2) {
        if (r1 == null && r2 == null)
            return true;
        if (r1 == null || r2 == null)
            return false;
        if (!(r1.info.equals(r2.info)))
            return false;
        return equals(r1.fS, r2.fS) && equals(r1.fD, r1.fD);
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public ABR<T> copy() {
        return null;
    }// crea una copia dell'albero,non usare l'aliasing

    public void build(T[] a) {

    }
    // crea l'albero a partire dal contenuto di a(ordinato per valori crescenti)
    // ci si aspetta che l'albero costruito sia bilanciato

    public boolean bilanciato() {
        return bilanciato(radice);
    }

    private boolean bilanciato(Nodo<T> radice) {
        if (radice == null) {
            return true;
        }
        int s1 = size(radice.fS);
        int s2 = size(radice.fD);
        if (Math.abs(s1 - s2) > 1)
            return false;
        return bilanciato(radice.fS) && bilanciato(radice.fD);
    }

    private void ToString(Nodo<T> radice, StringBuilder sb) {

        sb.append(radice.info);
        if (radice.fS != null) {
            sb.append("\n");
            ToString(radice.fS, sb);
        }
        if (radice.fD != null) {

            ToString(radice.fD, sb);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (radice != null) {
            ToString(radice, sb);
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        ABR<Integer> l = new ABR<>();
        l.add(10);
        l.add(15);
        l.add(3);
        l.add(8);
        l.add(20);
        LinkedList<Integer> l1 = new LinkedList<Integer>();
        l.postOrder(l1);
        LinkedList<Integer> l2 = new LinkedList<Integer>();
        l.inOrder(l2);
        LinkedList<Integer> l3 = new LinkedList<Integer>();
        l.preOrder(l3);
        System.out.println(l.toString());
        System.out.println(l1.toString());
        System.out.println(l2.toString());
        System.out.println(l3.toString());
    }

}
