package poo.esami;

public class Segmento {
    int x, yi, yf;

    public Segmento(int x, int yi, int yf) {
        if (yi > yf || yi < 0 || yf < 0 || x < 0)
            throw new IllegalArgumentException();
        this.x = x;
        this.yi = yi;
        this.yf = yf;
    }

    public Segmento(Segmento s) {
        this.x = s.x;
        this.yi = s.yi;
        this.yf = s.yf;
    }

    public String toString() {
        return "< x = " + x + ", yi = " + yi + ", yf = " + yf + ">";
    }

    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Segmento))
            return false;
        Segmento p = (Segmento) o;
        return (p.x == this.x && p.yi == this.yi && p.yf == this.yf);
    }

    public int hashCode() {
        int h = 0;
        h = this.x * 1 + this.yi * 2 + this.yf * 3;
        return h * this.x * this.yf * this.yi;
    }

    public int getX() {
        return this.x;
    }

    public int getYI() {
        return this.yi;
    }

    public int getYF() {
        return this.yf;
    }

    public boolean consecutivo(Segmento s) {
        if (Math.abs(s.getX() - this.getX()) > 5)
            return false;
        if (this.yf < s.yi || this.yi > s.yf)
            return false;
        return true;
    }
}
