package client;

import proxy.BanqueWS;
import proxy.BanqueService;
import proxy.Compte; // À vérifier selon vos classes générées

public class ClientWS {
    public static void main(String[] args) {
        try {
            // Initialisation du service
            BanqueWS service = new BanqueWS();
            BanqueService stub = service.getBanqueServicePort();

            // 1. Test de conversion de devise
            System.out.println("==== Test Conversion Euro -> Dinar ====");
            double montantEuro = 100;
            double montantDinar = stub.conversionEuroToDinar(montantEuro);
            System.out.println(montantEuro + " EUR = " + montantDinar + " DT");
            System.out.println();

            // 2. Test d'obtention d'informations sur un compte
            System.out.println("==== Test Obtention d'un Compte ====");
            int codeCompte = 1; // Exemple
            Compte compte = stub.getCompte(codeCompte);
            if (compte != null) {
                System.out.println("Code : " + compte.getCode());
                System.out.println("Solde : " + compte.getSolde());
                System.out.println("Date de création : " + compte.getDateCreation());
            } else {
                System.out.println("Compte introuvable");
            }
            System.out.println();

            // 3. Test d'obtention de la liste des comptes
            System.out.println("==== Test Liste des Comptes ====");
            java.util.List<Compte> listeComptes = stub.getComptes(); // ou List<Compte>
            System.out.println("Nombre de comptes : " + listeComptes.size());
            for (Compte c : listeComptes) {
                System.out.println("- Compte " + c.getCode() +
                        " | Solde : " + c.getSolde() + " DT");
            }

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel au service web :");
            e.printStackTrace();
        }
    }
}