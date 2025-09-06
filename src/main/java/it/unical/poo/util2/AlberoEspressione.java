package poo.util2;

import java.util.StringTokenizer;

public class AlberoEspressione {
    private static class Nodo {
        Nodo fS, fD;
    }

    private static class NodoOperando extends Nodo {
        int val;

        public String toString() {
            return "" + val;
        }
    }

    private static class NodoOperatore extends Nodo {
        char op;

        public String toString() {
            return "" + op;
        }
    }

    private Nodo radice = null;

    public void build(String expr) {

        if (!expr.matches("(\\d+|[\\+\\-\\*/\\(\\)])+"))
            throw new IllegalArgumentException();
        StringTokenizer st = new StringTokenizer(expr, "+-*/()", true);
        // buildEspressione(st);
    }

    private Nodo buildOperando(StringTokenizer st) {
        return null;
    }

    private Nodo buildEspressione(StringTokenizer st) {
        return null;
    }

    public void postOrder() {
        postOrder(radice);
    }

    public void postOrder(Nodo radice) {
        if (radice != null) {
            postOrder(radice.fS);
            postOrder(radice.fD);
            System.out.print(radice);
        }
    }

    public void preOrder() {
        preOrder(radice);
    }

    private void preOrder(Nodo radice) {
        if (radice != null) {
            System.out.print(radice);
            preOrder(radice.fS);
            preOrder(radice.fD);
        }
    }

    public void inOrder() {
        inOrder(radice);
        System.out.println();
    }

    private void inOrder(Nodo radice) {
        if (radice != null) {
            if (radice instanceof NodoOperatore)
                System.out.print("[");
            System.out.print(radice);
            if (radice instanceof NodoOperatore)
                System.out.print("]");
        }
    }
}
