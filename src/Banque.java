import java.util.ArrayList;
import java.util.List;

public class Banque {
	List<CompteBancaire> comptes;

	public Banque(List<CompteBancaire> comptes) {
		super();
		if (comptes == null) {
			this.comptes = new ArrayList<>();
		} else {
			this.comptes = comptes;
		}

	}

	void ajouterCompte(CompteBancaire compte) {
		this.comptes.add(compte);

	}

	void supprimerCompte(CompteBancaire compte) {
		this.comptes.remove(compte);

	}

	void appliquerInteretsSurTousLesComptes() {
		for(CompteBancaire cmpte:comptes) {
			cmpte.appliquerInteret();
		}

	}

	void afficherTousLesComptes() {
		for(CompteBancaire cmpte:comptes) {
			System.out.println(cmpte);
		}
	}

	double afficherSoldeTotal() {
		double soldetotal=0;
		for(CompteBancaire cmpte:comptes) {
			soldetotal+=cmpte.getSolde();
		}
		return soldetotal;
		
	}

	@Override
	public String toString() {
		return "Banque [comptes=" + comptes + "]";
	}

}
