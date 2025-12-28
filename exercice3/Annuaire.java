package exercice3;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Iterator;
import java.util.TreeMap;

public class Annuaire {

    public static void main(String[] args) {

       
        Map<String, Contact> annuaire = new HashMap<>();

 
        annuaire.put("Ali", new Contact("saida", "0612345678"));
        annuaire.put("Sara", new Contact("sanaa", "0623456789"));
        annuaire.put("Nora", new Contact("med", "0634567890"));
        annuaire.put("Yassine", new Contact("yassine", "0645678901"));
        annuaire.put("Omar", new Contact("omar", "0656789012"));

        String nomRecherche = "sanaa";

        if (annuaire.containsKey(nomRecherche)) {
            System.out.println(nomRecherche + " est dans l’annuaire.");
            System.out.println(annuaire.get(nomRecherche));
        } 
        else {
            System.out.println(nomRecherche + " n’est pas dans l’annuaire.");
        }

        String nomSupprimer = "siada";
        annuaire.remove(nomSupprimer);
        System.out.println(nomSupprimer + " a été supprimé.");
        System.out.println("\nAnnuaire (HashMap) :");
        
        Set<String> keys = annuaire.keySet();
        Iterator<String> it = keys.iterator();
        while (it.hasNext()) {
            String key = it.next();
            System.out.println("Clé: " + key + " → " + annuaire.get(key));
        }
        Map<String, Contact> annuaireTrie = new TreeMap<>(annuaire);
        System.out.println("\nAnnuaire trié par nom :");
        for (Map.Entry<String, Contact> entry : annuaireTrie.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println("\nNombre de contacts : " + annuaire.size());
        annuaire.clear();
        System.out.println("Annuaire vide ? " + annuaire.isEmpty());
    }
}
