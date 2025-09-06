package poo.lista_di_interi;

public class ListaDiInteri {
    // lista ordinata per valori crescenti
    private static class Nodo { // inner class static
        int info;
        Nodo next;
    }

    private Nodo inizio = null; // all'inizio la lista è vuota

    public void add(int x) {
        // creare un nodo con info=x e inserirlo in modo ordinato
        Nodo nuovo = new Nodo();
        nuovo.info = x;
        nuovo.next = null;
        if (inizio == null || inizio.info >= x) {
            nuovo.next = inizio;
            inizio = nuovo;
        } else {
            Nodo pre = null;
            Nodo cor = inizio;
            while (cor != null && cor.info < x) {
                pre = cor;
                cor = cor.next;
            }
            nuovo.next = cor;
            pre.next = nuovo;
        }
    }

    public void remove(int x) {// prima occorrenza
        Nodo cor = inizio;
        Nodo pre = inizio;
        Nodo suc = inizio.next;
        int cont = 0;
        if (suc == null && cor.info == x) {
            inizio = null;
            return;
        } else if (suc != null && cor.info == x) {
            inizio = suc;
            suc = suc.next;
        }

        while (cor != null) {
            if (cor.info == x) {
                pre.next = suc;
                return;
            }
            if (cont > 0) {
                pre = pre.next;
            }
            cor = cor.next;
            suc = suc.next;
            cont = 1;
        }
    }

    public void removeAll(int x) {

    }

    public int size() { // consulta la lista - supposta non vuota e creata
        int s = 0;
        Nodo cor = inizio;
        while (cor != null) {
            s++;
            cor = cor.next;
        }
        return s;
    }

    public boolean contains(int x) {
        Nodo cor = inizio;
        while (cor != null) {
            if (cor.info == x) {
                return true;
            }
            cor = cor.next; // avanza
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(100);
        Nodo cor = inizio;
        sb.append("[");
        while (cor != null) {
            sb.append(cor.info);
            if (cor.next != null)
                sb.append(", ");
            cor = cor.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        ListaDiInteri l = new ListaDiInteri();
        for (int i = 0; i < 100; i = i + 3) {
            l.add(i);
        }
        System.out.println(l.toString());
        System.out.println(l.size());
        for (int i = 0; i < 100; i = i + 6) {
            l.remove(i);
        }
        System.out.println(l.toString());
        System.out.println(l.size());
        System.out.println(l.contains(3));
    }
}
