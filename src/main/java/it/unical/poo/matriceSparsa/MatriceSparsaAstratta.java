package poo.matriceSparsa;

public abstract class MatriceSparsaAstratta implements MatriceSparsa {

    public String toString(int riga, int colonna) {
        String r = "";
        for (int i = 0; i < riga; i++) {
            for (int j = 0; j < colonna; j++) {
                if (get(i, j) != 0) {
                    r = r + "\n<" + i + "," + j + ">" + this.get(i, j) + "  ";
                }
            }
        }
        return r;
    }

    public int hashCode(int riga, int colonna) {
        int h = 0;
        int k = 0;
        for (int i = 0; i < riga; i++) {
            for (int j = 0; j < colonna; j++) {
                if (get(i, j) != 0) {
                    h = h + i;
                    k = k + j;
                }
            }
        }
        h = h * 2;
        k = k * 3;
        return h + k;
    }

    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof MatriceSparsaAstratta))
            return false;
        MatriceSparsaAstratta m = (MatriceSparsaAstratta) o;
        return this.hashCode() == m.hashCode();
    }
}
