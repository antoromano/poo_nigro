package poo.util2;

public class ABRbil<T extends Comparable<? super T>> {
    private static class Nodo<E>{
        E info;
        Nodo<E> fS,fD;
        int cfs,cfd;
    }
    private Nodo<T> radice=null;
    private int size = 0;
    public int size(){return size(radice);}
    private int size(Nodo<T> radice){
        if(radice==null){return  0;}
        return 1 + size(radice.fD) + size(radice.fS);
    }
    public void clear(){
        radice=null;
    }
    public boolean contains(T x){
        return contains(radice,x);
    }
    private boolean contains(Nodo<T> radice,T e){
        if(radice==null){
            return false;
        }
        if(radice.info.equals(e)){
        return true;}
        if(radice.info.compareTo(e)>0){
            return contains(radice.fS,e);
        }
        return contains(radice.fD, e);
    }
    public T get(T x){
        return get(radice,x);
    }
    private T get(Nodo<T> radice, T e) {
        if (radice == null)
            return null;
        if (radice.info.equals(e))
            return radice.info;
        if (radice.info.compareTo(e) > 0)
            return get(radice.fS, e);
        return get(radice.fD, e);
    }
    public Nodo<T> max(Nodo<T> r) {
        if (r == null) {
            return null;
        }
        if (r.fD == null) {
            return r;
        } else {
            return Max(r);
        }
    }
    private Nodo<T> Max(Nodo<T> r) {
        r = r.fD;
        return max(r);
    }
    public Nodo<T> min(Nodo<T> r) {
        if (r == null) {
            return null;
        }
        if (r.fS == null) {
            return r;
        } else {
            return Min(r);
        }
    }
    private Nodo<T> Min(Nodo<T> r) {
        r = r.fS;
        return min(r);
    }
    

}//classe ABRbil
