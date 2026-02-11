package td4;

import java.io.File;

public abstract class CarnetPersistant extends Carnet {
    protected String nomFichier;

    public CarnetPersistant() {
        super();
    }

    public CarnetPersistant(String nomFichier) {
        super();
        this.nomFichier = nomFichier;
        File file = new File(nomFichier);
        if (file.exists()) {
            charger(file);
        }
    }

    protected abstract void charger(File fichier);
    public abstract void enregistrerSous(String nomFichier);
}