package poo.util2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class BoundedBuffer<T> extends QueueAstratto<T> {
    private T[] buffer;
    private int in, out, size;

    @SuppressWarnings("unchecked")
    public BoundedBuffer(int n) {
        if (n < 1)
            throw new IllegalArgumentException();
        buffer = (T[]) new Object[n];
        in = 0;
        out = 0;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isFull() {
        return size == buffer.length;
    }

    public void add(T e) {
        if (isFull())
            throw new RuntimeException("Coda piena");

    }

    @Override
    public void offer(T x) {
        // TODO Auto-generated method stub

    }

    @Override
    public Iterator<T> iterator() {
        return new BoundedBufferIterator();
    }

    public class BoundedBufferIterator implements Iterator<T> {
        private int cor = -1;
        private boolean rimuovibile = false;

        public boolean hasNext() {
            if (cor == -1)
                return size > 0;
            return (cor + 1) % buffer.length != in;
        }

        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();
            if (cor == -1)
                cor = out;
            else
                cor = (cor + 1) % buffer.length;
            rimuovibile = true;
            return buffer[cor];
        }

        public void remove() {
            if (!rimuovibile)
                throw new IllegalStateException();
            rimuovibile = false;
            int j = (cor + 1) % buffer.length;
            while (j != in) {
                buffer[(j - 1 + buffer.length) % buffer.length] = buffer[j];
                j = (j + 1) % buffer.length;
            }
            size--;
            cor = (cor - 1 + buffer.length) % buffer.length;
            in = (in - 1 + buffer.length) % buffer.length;
            buffer[in] = null;
        }
    }
}
