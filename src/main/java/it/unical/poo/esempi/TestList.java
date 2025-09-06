package poo.esempi;

import java.util.*;

public class TestList {

    private static class MioComparatore implements Comparator<String> { // inner class o classe usa e getta
        public int compare(String s1, String s2) {
            if (s1.length() < s2.length())
                return -1;
            if (s1.length() > s2.length())
                return 1;
            return s1.compareTo(s2);
        }
    }

    public static void main(String... args) {
        List<String> ls = new ArrayList<>(Arrays.asList("ugo", "casa", "tana", "zeno", "dado", "abaco", "alberello"));

        System.out.println(ls);
        Collections.sort(ls);
        System.out.println(ls);

        Collections.sort(ls, new MioComparatore());
        System.out.println(ls);

        Collections.sort(ls, new Comparator<String>() { // estensione istanziazione "sl volo" di una classe anonima
            public int compare(String s1, String s2) {
                if (s1.length() < s2.length())
                    return -1;
                if (s1.length() > s2.length())
                    return 1;
                return s1.compareTo(s2);
            }
        });
        System.out.println(ls);

        Collections.sort(ls, (String s1, String s2) -> { // lamba expression al posto delle inner class
            if (s1.length() < s2.length())
                return -1;
            if (s1.length() > s2.length())
                return 1;
            return s1.compareTo(s2);
        });

        /*
         * List<Integer> li = new ArrayList<>(Arrays.asList(10, 4, 7, -2, 8, 14, -4));
         * System.out.println(li); li.remove((Integer) (-4)); System.out.println(li);
         * Collections.sort(li);
         */

    }
}
