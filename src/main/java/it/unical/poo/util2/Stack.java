package poo.util2;

import java.util.Iterator;

public interface Stack<T> extends Iterable<T> {

    default int size() {
        Iterator<T> it = this.iterator();
        int s = 0;
        while (it.hasNext()) {
            s++;
        }
        return s;
    }

    default void clear() {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    void push(T x); // aggiungi un elemento allo stack

    default T pop() {
        Iterator<T> it = this.iterator();
        T x = it.next();
        it.remove();
        return x;
    } // vede e elimina l'elemento in cima allo stack

    default T peek() {
        Iterator<T> it = this.iterator();
        T x = it.next();
        return x;
    } // vede l'elemento in cima allo stack ma non lo elimina

    default boolean isEmpty() {
        return size() == 0;
    }

    default boolean isFull() {
        return false;
    }

}// Stack
