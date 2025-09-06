package poo.doppioFile;

import java.util.Arrays;
import java.util.Comparator;

public class ComparatoreL implements Comparator<Parola> {

    @Override
    public int compare(Parola o1, Parola o2) {
        if (o1 == o2)
            return 0;
        String s1 = o1.getInfo();
        String s2 = o2.getInfo();
        if (s1.length() > s2.length())
            return 1;
        else if (s1.length() < s2.length())
            return -1;
        else {
            String[] a = new String[2];
            a[0] = s1;
            a[1] = s2;
            Arrays.sort(a);
            if (a[0] == s1) {
                return -1;
            }
            return 1;
        }
    }

}
