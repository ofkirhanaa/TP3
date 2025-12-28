package exercice4;

import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;

public class TestCollections {

    public static void main(String[] args) {

        LinkedList<Etudiant> listeEtudiants = new LinkedList<>();

        Etudiant e1 = new Etudiant(1, "Ali");
        e1.addNote(15); e1.addNote(12); e1.addNote(14);

        Etudiant e2 = new Etudiant(2, "Sara");
        e2.addNote(18); e2.addNote(16); e2.addNote(17);

        Etudiant e3 = new Etudiant(3, "Nora");
        e3.addNote(10); e3.addNote(12); e3.addNote(11);

        Etudiant e4 = new Etudiant(4, "Yassine");
        e4.addNote(14); e4.addNote(13); e4.addNote(15);

        Etudiant e5 = new Etudiant(5, "Hanaa");
        e5.addNote(16); e5.addNote(17); e5.addNote(18);

        listeEtudiants.add(e1);
        listeEtudiants.add(e2);
        listeEtudiants.add(e3);
        listeEtudiants.add(e4);
        listeEtudiants.add(e5);

        System.out.println("LinkedList des étudiants :");
        for (Etudiant e : listeEtudiants) {
            System.out.println(e);
        }

        Set<Etudiant> setEtudiants = new HashSet<>(listeEtudiants);

        System.out.println("\nHashSet des étudiants :");
        for (Etudiant e : setEtudiants) {
            System.out.println(e);
        }
    }
}

