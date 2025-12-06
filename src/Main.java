import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		CompteBancaire compte1 = new CompteEpargne(5, 100);
		CompteBancaire compte2 = new CompteEpargne(3, 200);
		CompteBancaire compteC1 = new CompteCourant(100);
		CompteBancaire compteC2 = new CompteCourant(500);

		List<CompteBancaire> comptes =new ArrayList<>();
		comptes.add(compteC2);
		comptes.add(compteC1);
		comptes.add(compte2);
		

		Banque B1 = new Banque(comptes);
		System.out.println(B1);
		B1.ajouterCompte(compte1);
		System.out.println(B1);
		B1.appliquerInteretsSurTousLesComptes();
		System.out.println("------------------" + B1);
		System.out.println(B1.afficherSoldeTotal());
		B1.supprimerCompte(compteC2);
		System.out.println(B1);
	}

}
