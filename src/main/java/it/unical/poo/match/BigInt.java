package poo.match;

import java.util.Iterator;

public interface BigInt extends Comparable<BigInt>, Iterable<Integer> {

    default String value() {
        String r = "";
        Iterator<Integer> it = this.iterator();
        while (it.hasNext()) {
            r = r + it.next().toString();
        }
        return r;

    }// ritorna il valore del BigInt sottoforma di stringa di caratteri

    default int length() {
        Iterator<Integer> it = this.iterator();
        int c = 0;
        while (it.hasNext()) {
            c++;
        }
        return c;
    } // ritorna il numero di cifre di questo BigInt

    BigInt factory(int x);

    BigInt incr();

    BigInt decr(); // eccezione se this è zero

    BigInt add(BigInt a);

    BigInt sub(BigInt s);// ritorna un BigInt con la differenza tra this e d; atteso this>=d

    BigInt mul(BigInt m);

    BigInt div(BigInt d);// ritorna il quoziente della divisione intera tra this e d; atteso this>=d

    BigInt rem(BigInt d); // ritorna il resto della divisione intera tra this e d; atteso this>=d

    BigInt pow(int exponent); // calcola la potenza this^exponent
}// BigInt
