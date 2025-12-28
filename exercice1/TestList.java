package exercice1;

import java.util.ArrayList;
import java.util.Collections;
public class TestList {

	public static void main(String[] args) {
		
		        ArrayList<Personne> personnes = new ArrayList<>();

		        personnes.add(new Personne("soukaina", 30));
		        personnes.add(new Personne("Sara", 22));
		        personnes.add(new Personne("hanaa", 28));
		        personnes.add(new Personne("lamiaa", 25));
		        personnes.add(new Personne("Ali", 35));

		    
		        System.out.println("Liste non triée :");
		        for (Personne p : personnes) {
		            System.out.println(p);
		        }

		     
		        Collections.sort(personnes);

		        System.out.println("\nListe triée par âge :");
		        for (Personne p : personnes) {
		            System.out.println(p);
		        }

		        Personne pRecherche = new Personne("Sara", 22);
		        System.out.println("\nSara 22 existe ? " + personnes.contains(pRecherche));
		       
		        personnes.remove(pRecherche);

		        System.out.println("\nListe après suppression :");
		        for (Personne p : personnes) {
		            System.out.println(p);
		        }
		    }
		}
	
