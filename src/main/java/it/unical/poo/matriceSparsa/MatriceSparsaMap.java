package poo.matriceSparsa;

public class MatriceSparsaMap extends MatriceSparsaAstratta {
    int n;

    public String toString() {
        return super.toString(n, n);
    }

    public int hashCode() {
        return super.hashCode(n, n);
    }

    @Override
    public int getN() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public void clear() {
        // TODO Auto-generated method stub

    }

    @Override
    public double grado() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int get(int i, int j) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public void set(int i, int j, int v) {
        // TODO Auto-generated method stub

    }

    @Override
    public void crea() {
        // TODO Auto-generated method stub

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
}
