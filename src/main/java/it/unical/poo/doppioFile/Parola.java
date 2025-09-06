package poo.doppioFile;

import java.util.Arrays;

public class Parola implements Comparable<Parola> {

    private String info;

    @Override
    public int compareTo(Parola o) {
        if (o == this)
            return 0;
        String t = this.info;
        String oo = o.info;
        if (t.length() > oo.length())
            return 1;
        else if (t.length() < oo.length())
            return -1;
        else {
            String[] a = new String[2];
            a[0] = t;
            a[1] = oo;
            Arrays.sort(a);
            if (a[0] == t) {
                return -1;
            }
            return 1;
        }

    }

    public Parola(String s) {
        this.info = s;
    }

    public int getLenght() {
        return info.length();
    }

    public String getInfo() {
        return info;
    }

    public static void main(String[] args) {
        Parola p = new Parola("AAntonio");
        System.out.println(p.getLenght());
        Parola p1 = new Parola("Bntonio");
        System.out.println(p.compareTo(p1));

    }

}