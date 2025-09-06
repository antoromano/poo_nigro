package poo.match;

import java.util.Iterator;
import java.util.LinkedList;

public class BigIntLL extends AbstractBigInt {

    LinkedList<Integer> lista;

    public BigIntLL() {
        lista = new LinkedList<Integer>();
    }

    public BigIntLL(int x) {
        lista = new LinkedList<Integer>();
        while (x > 0) {
            lista.addFirst(x % 10);
            x = x / 10;
        }
    }

    public BigIntLL(BigIntLL x) {
        lista = new LinkedList<Integer>();
        Iterator<Integer> it = x.iterator();
        while (it.hasNext()) {
            lista.add(it.next());
        }
    }

    public BigIntLL(LinkedList<Integer> l) {
        lista = new LinkedList<Integer>();
        for (Integer i : l) {
            lista.addLast(i);
        }
    }

    @Override
    public BigIntLL incr() {
        BigIntLL n = new BigIntLL(this.lista);
        n.incr(n.lista);
        return n;

    }

    private void incr(LinkedList<Integer> l) {
        if (l.isEmpty()) {
            l.addFirst(1);
            return;
        }
        Integer x = l.removeLast();
        if (x >= 0 && x < 9) {
            x++;
            l.addLast(x);
            return;
        } else {
            incr(l);
            l.addLast(0);
            return;
        }
    }

    @Override
    public BigIntLL decr() {
        BigIntLL n = new BigIntLL(this.lista);
        n.decr(n.lista);
        return n;
    }

    private void decr(LinkedList<Integer> l) {
        Integer x = l.removeLast();
        if (x > 0 && x <= 9) {
            x--;
            if (x == 0) {
                return;
            }
            l.addLast(x);
            return;
        } else {
            decr(l);
            l.addLast(9);
            return;
        }
    }

    @Override
    public BigIntLL add(BigInt a) {
        BigIntLL p = (BigIntLL) a;
        BigIntLL n = new BigIntLL();
        add(this, p, n, 0);
        return n;
    }

    public void add(BigIntLL a, BigIntLL b, BigIntLL s, int r) {
        if (a.lista.isEmpty() && b.lista.isEmpty())
            return;
        else if (a.lista.isEmpty() && !b.lista.isEmpty()) {
            Integer x = b.lista.removeLast();
            s.lista.addFirst(x % 10);
            add(a, b, s, x / 10);
        } else if (!a.lista.isEmpty() && b.lista.isEmpty()) {
            Integer x = a.lista.removeLast();
            s.lista.addFirst(x % 10);
            add(a, b, s, x / 10);
        } else {
            Integer x = a.lista.removeLast();
            Integer y = b.lista.removeLast();
            Integer z = x + y + r;
            s.lista.addFirst(z % 10);
            add(a, b, s, z / 10);
        }
    }

    @Override
    public BigIntLL sub(BigInt s) {
        BigIntLL p = (BigIntLL) s;
        BigIntLL n = new BigIntLL();
        if (this.compareTo(p) >= 0) {
            sub(this, p, n);
        } else {
            sub(p, this, n);
        }
        return n;
    }

    public static void main(String[] args) {
        BigIntLL a = new BigIntLL(90);
        BigIntLL b = new BigIntLL(10);
        BigIntLL n = new BigIntLL();
        // BigIntLL n = a.sub(b);
        System.out.println(n.toString());
    }

    private void sub(BigIntLL a, BigIntLL b, BigIntLL s) {
        if (a.lista.isEmpty() && b.lista.isEmpty()) {
            return;
        } else if (!(a.lista.isEmpty()) && b.lista.isEmpty()) {
            s.lista.addFirst(a.lista.removeLast());
            sub(a, b, s);
        }
        Integer x = a.lista.removeLast();
        Integer y = b.lista.removeLast();
        System.out.println(x + " " + y);
        Integer z;
        if (x < y) {
            z = (x * 10) - y;
            s.lista.addFirst(z);
            z = a.lista.removeLast();
            if (z == 0) {
                a.lista.addLast(9);
            } else {
                z--;
                a.lista.addLast(z);
            }
            sub(a, b, s);
        } else {
            z = x - y;
            s.lista.addFirst(z);
            sub(a, b, s);
        }

    }

    @Override
    public BigInt mul(BigInt m) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public BigInt div(BigInt d) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public BigInt rem(BigInt d) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public BigInt pow(int exponent) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int compareTo(BigInt o) {
        BigIntLL n = (BigIntLL) o;
        BigIntLL n2 = new BigIntLL(this);
        if (this.length() > o.length())
            return 1;
        else if (this.length() < o.length())
            return -1;
        else {
            while (n.length() > 0 && n2.length() > 0) {
                Integer x = this.lista.removeFirst();
                Integer y = n.lista.removeFirst();
                if (x > y)
                    return 1;
                if (x < y)
                    return -1;
            }
            return 0;
        }
    }

    @Override
    public Iterator<Integer> iterator() {
        return lista.iterator();
    }

    @Override
    public BigInt factory(int x) {
        // TODO Auto-generated method stub
        return null;
    }

}
