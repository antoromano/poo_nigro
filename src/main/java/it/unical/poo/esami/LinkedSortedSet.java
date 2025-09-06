package poo.esami;

import java.util.Comparator;
import java.util.Iterator;

public class LinkedSortedSet<T> extends SortedSetAstratto<T> {

    Nodo<T> radice;
    Comparator<T> comp;

    public LinkedSortedSet(Comparator<T> c) {
        this.comp = c;
        radice = null;
    }

    private class Nodo<E> {
        Nodo<E> next;
        E info;
    }

    @Override
    public Comparator<T> getComparator() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setComparatorAndSort(Comparator<T> c) {
        // TODO Auto-generated method stub
    }

    @Override
    public boolean add(T e) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean addAll(SortedSet<T> i) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

}
