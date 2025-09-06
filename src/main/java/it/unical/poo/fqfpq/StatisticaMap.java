package poo.fqfpq;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class StatisticaMap implements Statistica {

    private Map<String, Integer> fp = new TreeMap<>();
    private Map<String, Map<String, Integer>> fpq = new TreeMap<>();

    @Override
    public void arrivoParola(String p) {
        if (fp.get(p) != null) {
            fp.put(p, fp.get(p) + 1);
        } else {
            fp.put(p, 1);
        }
    }

    @Override
    public int frequenza(String p) {
        return fp.get(p);
    }

    @Override
    public void paroleConsecutive(String p, String q) {
        if (!fp.containsKey(p) || !fp.containsKey(q)) {
            throw new RuntimeException("Parole non trovate!");
        }
        Map<String, Integer> app = fpq.get(p);
        if (!app.containsKey(q)) {
            app.put(q, 0);
        }
        if (app.containsKey(q)) {
            app.put(q, app.get(q) + 1);
        }
    }

    @Override
    public int frequenzaCoppie(String p, String d) {
        if (fpq.containsKey(p)) {
            if (fpq.get(p).containsKey(d)) {
                return fpq.get(p).get(d);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    @Override
    public int numTotaleParole() {
        int cont = 0;
        for (String s : fp.keySet()) {
            cont = cont + fp.get(s);
        }
        return cont;
    }

    @Override
    public String parolaCheSeguePiuFrequentemente(String target) {
        Set<String> l = fpq.get(target).keySet();
        String r = null;
        int max = -1;
        for (String s : l) {
            if (fpq.get(target).get(s) > max) {
                r = s;
                max = fpq.get(target).get(s);
            }
        }
        return r;
    }

    @Override
    public String parolaCheSegueMenoFrequentemente(String target) {
        if (!fp.containsKey(target))
            throw new RuntimeException();
        Set<String> l = fpq.get(target).keySet();
        Iterator<String> it = l.iterator();
        String r = null;
        if (it.hasNext()) {
            r = it.next();
        } else {
            return null;
        }
        int min = fpq.get(target).get(r);
        while (it.hasNext()) {
            String rr = it.next();
            if (fpq.get(target).get(rr) < min) {
                r = rr;
                min = fpq.get(target).get(rr);
            }
        }
        return r;
    }

    public String parolaCheSegueMenoFrequentementeNigro(String target) {
        if (!fp.containsKey(target))
            throw new RuntimeException();
        Set<String> l = fpq.get(target).keySet();
        String r = null;
        int min = Integer.MAX_VALUE;
        for (String s : l) {
            if (fpq.get(target).get(s) < min) {
                r = s;
                min = fpq.get(target).get(s);
            }
        }
        return r;
    }

}
