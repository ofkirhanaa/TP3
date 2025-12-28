package exercice5;

import java.util.HashMap;
import java.util.Map;


public class Groupe {

    private String nomGroupe;
    private HashMap<Integer, Etudiant> etudiants;

    public Groupe(String nomGroupe) {
        this.nomGroupe = nomGroupe;
        this.etudiants = new HashMap<>();
    }

    public String getNomGroupe() {
        return nomGroupe;
    }

    public void ajouterEtudiant(Etudiant e) {
        etudiants.put(e.getMatricule(), e);
    }

    public Etudiant rechercherEtudiant(int matricule) {
        return etudiants.get(matricule);
    }

    public void supprimerEtudiant(int matricule) {
        etudiants.remove(matricule);
    }

    public Map<Integer, Etudiant> getEtudiants() {
        return etudiants;
    }
}
