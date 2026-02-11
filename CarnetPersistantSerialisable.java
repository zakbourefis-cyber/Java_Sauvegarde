package td4;

import java.io.*;
import java.util.ArrayList;

public class CarnetPersistantSerialisable extends CarnetPersistant {

    public CarnetPersistantSerialisable() { super(); }
    public CarnetPersistantSerialisable(String nomFichier) { super(nomFichier); }

    @Override
    protected void charger(File fichier) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichier))) {
            this.contacts = (ArrayList<Contact>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void enregistrerSous(String nomFichier) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            oos.writeObject(this.contacts);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}