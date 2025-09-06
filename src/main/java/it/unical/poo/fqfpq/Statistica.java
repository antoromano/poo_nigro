package poo.fqfpq;

public interface Statistica {
    void arrivoParola(String p); // si aggiunge una parola alla statistica e la memorizza, se è già uscita si
                                 // aumenta la frequenza

    int frequenza(String p); // ritorza il numero di volte che p viene ripetuta nel testo

    void paroleConsecutive(String p, String d); // dico a statistica che p e d sono parole consecutive

    int frequenzaCoppie(String p, String d); // ritorna il numero di volte che p e d sono consecutive nel testo

    int numTotaleParole(); // ritorna il numero totale di parole nel testo

    String parolaCheSeguePiuFrequentemente(String target);// la parola target da quale altra parola è seguita più
                                                          // frequentemente

    String parolaCheSegueMenoFrequentemente(String target);// la parola target da quale altra parola è seguita meno
                                                           // frequentemente
}
