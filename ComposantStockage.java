package techstore;

public class ComposantStockage extends Article implements Garantissable {
    private int capacite;

    public ComposantStockage(int id, String nom, String reference, double prix, int capacite) {
        super(id, nom, reference, prix);
        this.capacite = capacite;
    }

    /** 1 an si capacite <= 500, sinon 2 ans. */
    @Override
    public int garantirAppareil() {
        return capacite <= 500 ? 1 : 2;
    }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

    @Override
    public String toString() {
        return "ComposantStockage [" + super.toString() + ", capacite=" + capacite + "]";
    }
}
