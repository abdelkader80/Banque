
public  abstract class CompteBancaire implements OperationBancaire {

	private double solde;
	public double getSolde() {
		return solde;
	}

	public void setSolde(double solde) {
		this.solde = solde;
	}

	@Override
	public void deposer(double montant) {
		solde=montant+solde;
		
	}

	public CompteBancaire(double solde) {
		super();
		this.solde = solde;
	}

	@Override
	public void retirer(double montant)  throws SoldeInsuffisantException{
		if(montant>solde) {
			throw new SoldeInsuffisantException("solde insuffisant");
		}else {
			solde=solde-montant;
		}
		
	}

	@Override
	public double consulterSolde() {
		// TODO Auto-generated method stub
		return 0;
	}

	

}
