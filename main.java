package td4;

public class main {
    public static void main(String[] args) {
        // Test version Texte
        CarnetPersistant cp = new CarnetPersistantTexte();
        cp.ajouter(new Contact("Kevin", "l1nuxEXE@gmail.com"));
        cp.ajouter(new Contact("Abramian", "abramiak@gmail.com"));
        cp.enregistrerSous("carnet.txt");

        // Rechargement
        CarnetPersistant cpBis = new CarnetPersistantTexte("carnet.txt");
        System.out.println("--- Carnet Texte Rechargé ---");
        System.out.println(cpBis);
    }
}