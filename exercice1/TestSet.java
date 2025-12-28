package exercice1;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;


public class TestSet {

    public static void main(String[] args) {

    	Set<Personne> hash = new HashSet<>();

        hash.add(new Personne("tarik", 30));
        hash.add(new Personne("hanaa", 22));
        hash.add(new Personne("ghita", 25));
        hash.add(new Personne("tarik", 30)); 
        hash.add(new Personne("Youssef", 28));

        System.out.println("Contenu du HashSet :");
        System.out.println(hash);

        TreeSet<Personne> treeset = new TreeSet<>(hash);

        System.out.println("La liste triée est :");
        System.out.println(treeset);
    }
}