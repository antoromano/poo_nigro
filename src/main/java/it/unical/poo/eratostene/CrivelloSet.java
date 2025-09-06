package poo.eratostene;

import java.util.*;

public class CrivelloSet extends CrivelloAstratto {
    private Set<Integer> crivello = new TreeSet<>();
    private Set<Integer> primi = new TreeSet<>();
    private final int N;

    public CrivelloSet(final int N) {
        if (N <= 1) {
            throw new IllegalArgumentException();
        }
        for (int i = 2; i <= N; ++i)
            crivello.add(i);
        this.N = N;
    }

    public Iterator<Integer> iterator() {
        return primi.iterator();
    }

    public void filtra() {
        Iterator<Integer> it = null;
        while (!crivello.isEmpty()) { // estrazione del minimo dal crivello
            it = crivello.iterator();
            int min = it.next();
            primi.add(min);
            // rimozione di tutti i multipli
            int m = min;
            while (m <= N) {
                crivello.remove(m);
                m = m + min;
            }

        }
    }// filtra

    public static void main(String... args) {
        Crivello c = new CrivelloSet(1000);
        c.filtra();
        System.out.println(c.toString());
    }
}// CrivelloSet
