package poo.matriceSparsa;

public interface MatriceSparsa {
    int getN(); // dimensioni matrice

    void clear(); // svuota

    double grado(); // percentuali elementi non nulli rispetto al n di posti

    int get(int i, int j); // ritorna m[i][j]

    void set(int i, int j, int v); // assegna v a m[i][j]

    void crea(); // factory m vuota

    MatriceSparsa add(MatriceSparsa m); // matrice somma tra this e m

    MatriceSparsa mul(MatriceSparsa m); // matrice prodoto tre this e m

    boolean simmetrica();// se la matrice è simmetrica rispetto alla diagonale
}
