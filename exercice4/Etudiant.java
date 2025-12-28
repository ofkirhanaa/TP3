package exercice4;
import java.util.ArrayList;
import java.util.Objects;

public class Etudiant {

    private int matricule;
    private String nom;
    private ArrayList<Integer> notes;

    public Etudiant(int matricule, String nom) {
        this.matricule = matricule;
        this.nom = nom;
        this.notes = new ArrayList<>();
    }

    public int getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public ArrayList<Integer> getNotes() {
        return notes;
    }

    public void addNote(int note) {
        notes.add(note);
    }

    public double calculerMoyenne() {
        if (notes.isEmpty()) return 0.0;
        int somme = 0;
        for (int note : notes) {
            somme += note;
        }
        return (double) somme / notes.size();
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Etudiant)) return false;
        Etudiant etudiant = (Etudiant) o;
        return matricule == etudiant.matricule;
    }
    public int hashCode() {
        return Objects.hash(matricule);
    }

    public String toString() {
        return "Etudiant{" +"matricule=" + matricule +", nom='" + nom + '\'' +", moyenne=" + calculerMoyenne() + '}';
    }
}
