package td4;

import java.util.ArrayList;

public class Carnet {
    // 'protected' permet aux classes persistantes d'y accéder
    protected ArrayList<Contact> contacts;

    public Carnet() {
        this.contacts = new ArrayList<>();
    }

    public void ajouter(Contact c) {
        contacts.add(c);
    }

    @Override
    public String toString() {
        if (contacts.isEmpty()) return "Carnet vide.";
        
        StringBuilder res = new StringBuilder();
        for (Contact c : contacts) {
            res.append(c.toString()).append("\n");
        }
        return res.toString();
    }
}