package techstore;

public class TestHeritage {
    public static void main(String[] args) {
        Adulte a1 = new Adulte("Amine", 35, "71000000", "Ingénieur");
        a1.afficherIdentite();
        Enfant e1 = new Enfant("Sami", 10, "72000000", "École primaire");
        Bebe b1 = new Bebe("Lina", 1, "73000000", true);

        System.out.println(a1);
        System.out.println(e1);
        System.out.println(b1);

        // Travail demandé 20 : appel à getNom() et getTelephone()
        System.out.println(a1.getNom() + " - tél : " + a1.getTelephone());

        // Test de l'énumération
        TypePersonne type = TypePersonne.ADULTE;
        System.out.println(type);
        for (TypePersonne t : TypePersonne.values()) {
            System.out.println(t);
        }
    }
}
