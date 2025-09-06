package poo.matriceSparsa;

public class MatriceSparsaLinked extends MatriceSparsaAstratta {
    private int riga;
    private int colonna;

    private class Nodo {
        Nodo next;
        int riga;
        int colonna;
        int v;
    }

    private Nodo first;
    private Nodo last;
    private int size;

    public String toString() {
        return super.toString(riga, colonna);
    }

    public int hashCode() {
        return super.hashCode(riga, colonna);
    }

    public MatriceSparsaLinked() {
        crea();
    }

    public MatriceSparsaLinked(int n) {
        riga = n;
        colonna = n;
        size = 0;
    }

    @Override
    public int getN() {
        return size;
    }

    @Override
    public void clear() {
        first = null;
        last = null;
        size = 0;
    }

    @Override
    public double grado() {
        int tot = colonna * riga;
        return (double) size / tot * 100;
    }

    @Override
    public int get(int i, int j) {
        if (i >= riga || j >= colonna)
            throw new IllegalArgumentException();
        int r = get(first, i, j);
        return r;
    }

    private int get(Nodo n, int r, int c) {
        if (n == null) {
            return 0;
        }
        if (n.riga == r && n.colonna == c) {
            return n.v;
        } else {
            return get(n.next, r, c);
        }
    }

    @Override
    public void set(int i, int j, int v) {
        if (i >= riga || j >= colonna) {
            throw new IllegalArgumentException();
        }
        Nodo nuovo = new Nodo();
        nuovo.riga = i;
        nuovo.colonna = j;
        nuovo.v = v;
        set(first, nuovo);
    }

    private void set(Nodo n, Nodo nuovo) {
        if (n != null) {
            if (n.riga == nuovo.riga && n.colonna == nuovo.colonna) {
                n.v = nuovo.v;
                return;
            } else {
                set(n.next, nuovo);
                return;
            }
        } else {
            size++;
            if (n == first && first == last) {
                first = nuovo;
                last = nuovo;
                return;
            } else {
                last.next = nuovo;
                last = nuovo;
            }
        }

    }

    @Override
    public void crea() {
        riga = 1000;
        colonna = 1000;
        size = 0;
    }

    @Override
    public MatriceSparsa add(MatriceSparsa m) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public MatriceSparsa mul(MatriceSparsa m) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean simmetrica() {
        // TODO Auto-generated method stub
        return false;
    }

    public static void main(String[] args) {
        MatriceSparsaLinked l = new MatriceSparsaLinked(100);
        l.set(1, 1, 1);
        l.set(4, 1, 5);
        l.set(4, 1, 7);
        System.out.println(l.toString());
        System.out.println(l.hashCode());
        MatriceSparsaLinked l2 = new MatriceSparsaLinked(100);
        l2.set(1, 1, 1);
        l2.set(4, 1, 7);
        System.out.println(l2.toString());
        System.out.println(l2.hashCode());
        MatriceSparsaLinked l3 = new MatriceSparsaLinked(100);
        l3.set(1, 1, 1);
        l3.set(1, 4, 5);
        System.out.println(l3.toString());
        System.out.println(l3.hashCode());
        System.out.println(l.getN());
    }
}
