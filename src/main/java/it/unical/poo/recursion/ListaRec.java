package poo.recursion;

import java.util.Iterator;

import poo.util2.CollezioneOrdinata;

public class ListaRec<T extends Comparable<? super T>> implements CollezioneOrdinata<T> {
    private static class Nodo<E> {
        E info;
        Nodo<E> next;
    }

    private Nodo<T> lista = null; // puntatore di testa (first)

    public int size(Nodo<T> lista) {
        if (lista == null)
            return 0;
        return 1 + size(lista.next);
    }

    public boolean contains(T e) {
        return contains(lista, e);
    }

    private boolean contains(Nodo<T> lista, T e) {
        if (lista == null)
            return false;
        if (lista.info.equals(e))
            return true;
        return contains(lista.next, e);
    }

    public T get(T e) {
        return get(lista, e);
    }

    private T get(Nodo<T> lista, T e) {
        if (lista == null)
            return null;
        if (lista.info.equals(e))
            return lista.info;
        return get(lista.next, e);
    }

    public void add(T e) {
        lista = add(lista, e); // aggiungo l'elemento "e" alla lista,la lista cambia dopo l'add
    }// assegna alla lista il Nodo<T> ottenuto dal metodo ricorsivo

    private Nodo<T> add(Nodo<T> lista, T e) {
        if (lista == null) {
            Nodo<T> n = new Nodo<>();
            n.info = e;
            n.next = lista;
            return n;
        }
        if (lista.info.compareTo(e) >= 0) {
            Nodo<T> n = new Nodo<>();
            n.info = e;
            n.next = lista;
            return n;
        }
        lista.next = add(lista.next, e);
        return lista;
    }

    public void remove(T e) {
        lista = remove(lista, e);
    }

    private Nodo<T> remove(Nodo<T> lista, T e) {
        if (lista == null)
            return null;
        if (lista.info.equals(e)) {
            return lista.next;
        }
        lista.next = remove(lista.next, e);
        return lista;
    }

    public Iterator<T> iterator() {
        return new ListaRecIterator();
    }

    private class ListaRecIterator implements Iterator<T> {
        Nodo<T> pre = null, cor = null;

        public boolean hasNext() {
            return false;
        }

        public T next() {
            return null;
        }

        public void remove() {

        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        toString(lista, sb);
        sb.append("]");
        return sb.toString();
    }

    private void toString(Nodo<T> lista, StringBuilder sb) {
        if (lista == null)
            return;
        sb.append(lista.info);

        if (lista.next != null) {
            sb.append(", ");
        }
        toString(lista.next, sb);
    }

    @SuppressWarnings("unchecked")
    public boolean equals(Object o) {
        if (!(o instanceof ListaRec))
            return false;
        if (o == this)
            return true;
        ListaRec<T> l = (ListaRec<T>) o;
        return equals(lista, l.lista);
    }

    private boolean equals(Nodo<T> lista1, Nodo<T> lista2) {
        if (lista == null && lista2 == null)
            return true;
        if (lista1 == null || lista2 == null)
            return false;
        if (!lista1.info.equals(lista2.info))
            return false;
        return equals(lista1.next, lista2.next);
    }

    private final int MUL = 83;

    public int hashCode() {
        int r = 0;
        return hashCode(lista, r);
    }

    private int hashCode(Nodo<T> lista, int r) {
        r = r + hashCode(lista.next, r) + MUL;
        return r;
    }

    public static void main(String[] args) {
        ListaRec<Integer> l = new ListaRec<>();

    }
}