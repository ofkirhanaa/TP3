package exercice1;
import java.util.Objects;
public class Personne implements Comparable<Personne> {

    private String nom;
    private int age;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }

    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public boolean equals(Object ob) {
        if (this == ob) return true;
        
        if (!(ob instanceof Personne)) return false;
        
        Personne personne = (Personne) ob;
        return age == personne.age && nom.equals(personne.nom);
    }

    public int hashCode() {
        return Objects.hash(nom, age);
    }

    public int compareTo(Personne p) {
        return Integer.compare(this.age, p.age);
    }

    public String toString() {
        return "Personne{nom='" + nom + "', age=" + age + "}";
    }
}