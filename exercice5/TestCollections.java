package exercice5;
import java.util.TreeMap;
import java.util.Map;

public class TestCollections {

    public static void main(String[] args) {

        Groupe groupe = new Groupe("Groupe A");

        Etudiant e1 = new Etudiant(101, "Ali");
        e1.addNote(15); e1.addNote(12);

        Etudiant e2 = new Etudiant(103, "Sara");
        e2.addNote(18); e2.addNote(16);

        Etudiant e3 = new Etudiant(102, "Nora");
        e3.addNote(10); e3.addNote(12);

        Etudiant e4 = new Etudiant(105, "Yassine");
        e4.addNote(14); e4.addNote(13);

        Etudiant e5 = new Etudiant(104, "Hanaa");
        e5.addNote(16); e5.addNote(17);

        
        groupe.ajouterEtudiant(e1);
        groupe.ajouterEtudiant(e2);
        groupe.ajouterEtudiant(e3);
        groupe.ajouterEtudiant(e4);
        groupe.ajouterEtudiant(e5);

       
        TreeMap<Integer, Etudiant> tree = new TreeMap<>(groupe.getEtudiants());

        System.out.println("Étudiants triés par matricule :");
        for (Map.Entry<Integer, Etudiant> entry : tree.entrySet()) {
            System.out.println("Matricule: " + entry.getKey() + " → " + entry.getValue());
        }

        int matriculeRecherche = 103;
        Etudiant found = groupe.rechercherEtudiant(matriculeRecherche);
        System.out.println("\nRecherche du matricule " + matriculeRecherche + " : " + found);

        int matriculeSupprimer = 102;
        groupe.supprimerEtudiant(matriculeSupprimer);
        System.out.println("\nAprès suppression du matricule " + matriculeSupprimer + " :");
        for (Map.Entry<Integer, Etudiant> entry : groupe.getEtudiants().entrySet()) {
            System.out.println("Matricule: " + entry.getKey() + " → " + entry.getValue());
        }
    }
}
