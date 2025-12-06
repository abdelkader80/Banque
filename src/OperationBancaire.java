
public interface OperationBancaire {
	void deposer(double montant);
	void retirer(double montant) throws SoldeInsuffisantException;
	double consulterSolde();
	void appliquerInteret();

}
