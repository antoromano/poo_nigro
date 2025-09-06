package poo.doppioFile;

public abstract class Collezione<T> implements Iterable<Parola> {

    public void add(T x) {

    }

    public T remove(T x) {
        return null;
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    public boolean equals(Object o) {
        return false;
    }

    @Override
    public int hashCode() {
        return 0;
    }
}
