package td4;

import java.io.*;
import java.util.StringTokenizer;

public class CarnetPersistantTexte extends CarnetPersistant {

    public CarnetPersistantTexte() { super(); }
    public CarnetPersistantTexte(String nomFichier) { super(nomFichier); }

    @Override
    protected void charger(File fichier) {
        try (BufferedReader br = new BufferedReader(new FileReader(fichier))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                StringTokenizer st = new StringTokenizer(ligne, Contact.TOKEN);
                if (st.countTokens() >= 2) {
                    ajouter(new Contact(st.nextToken(), st.nextToken()));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void enregistrerSous(String nomFichier) {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(nomFichier)))) {
            for (Contact c : contacts) {
                pw.println(c.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}