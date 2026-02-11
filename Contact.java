package td4;
import java.io.Serializable;

public class Contact implements Serializable{
    public static final String TOKEN = "/"; 
    private String nom, email;

    public Contact(String nom, String email) {
        this.nom = nom;
        this.email = email;
    }

    @Override
    public String toString() {
        return nom + TOKEN + email;
    }
}