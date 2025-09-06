package poo.palestra;

public class Attività {

    final String nome;
    private double fatturato;
    private double spese;
    private double utileNetto;

    public double getFatturato() {
        return fatturato;
    }

    public double getSpese() {
        return spese;
    }

    public double getUtile() {
        return utileNetto;
    }

    public void setFatturato(double più, int numeroAbb, boolean aggiungi) {
        if (aggiungi) {
            fatturato = fatturato + più;
            aggiornaSpese(numeroAbb, aggiungi);
            aggiornaNetto();
        } else {
            fatturato = fatturato - più;
            aggiornaSpese(numeroAbb, aggiungi);
            aggiornaNetto();
        }

    }

    public void aggiornaSpese(int numeroAbb, boolean aggiungi) {
        if (aggiungi)
            spese = spese + 22 * numeroAbb;
        else
            spese = spese - 22 * numeroAbb;
    }

    public void aggiornaNetto() {
        utileNetto = fatturato - spese;
    }

    public Attività(String nome) {
        this.nome = nome;
        this.fatturato = 0;
        this.spese = 0;
        this.utileNetto = 0;
    }
}
