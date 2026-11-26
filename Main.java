package techstore;

public class Main {
    public static void main(String[] args) {
        // 4.1 - Test de l'énumération SystemeExploitation
        SystemeExploitation s1 = SystemeExploitation.Windows;
        SystemeExploitation s2 = SystemeExploitation.Ubuntu;
        System.out.println(s1);
        System.out.println(s2);

        System.out.println("--- Valeurs autorisées ---");
        for (SystemeExploitation s : SystemeExploitation.values()) {
            System.out.println(s);
        }

        // 4.3 - Test de la hiérarchie TechStore
        System.out.println("--- Articles TechStore ---");
        Mobile m = new Mobile(1, "Galaxy S", "MOB-001", 1500.0, 6.1, "Snapdragon", 8,
                SystemeExploitation.Android, 48.0, 12.0, 2, 4500);
        OrdinateurPortable p = new OrdinateurPortable(2, "ThinkPad", "PC-002", 2800.0, 15.6, "Intel i7",
                16, SystemeExploitation.Windows, 512, "Intel Iris", 5000);
        OrdinateurDeBureau d = new OrdinateurDeBureau(3, "Optiplex", "PC-003", 1800.0, 24.0, "Intel i5",
                8, SystemeExploitation.Ubuntu, 1000, "NVIDIA GTX", "500W");
        ComposantStockage c = new ComposantStockage(4, "SSD Samsung", "SSD-004", 250.0, 1000);
        Peripheriques per = new Peripheriques(5, "Souris", "PER-005", 40.0, "Bluetooth", "sans fil");

        System.out.println(m + "\n  Garantie : " + m.garantirAppareil() + " an(s)");
        System.out.println(p + "\n  Garantie : " + p.garantirAppareil() + " an(s)");
        System.out.println(d + "\n  Garantie : " + d.garantirAppareil() + " an(s)");
        System.out.println(c + "\n  Garantie : " + c.garantirAppareil() + " an(s)");
        System.out.println(per);
    }
}
