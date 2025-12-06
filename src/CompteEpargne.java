
public class CompteEpargne extends CompteBancaire {
 
	private double tauxinteret;
	public double getTaux() {
		return tauxinteret;
	}
	public CompteEpargne(double tauxinteret, double solde) {
		super(solde);
		this.tauxinteret = tauxinteret;
	}
	public void setTaux(double taux) {
		this.tauxinteret = taux;
	}
	@Override
	public void appliquerInteret() {
		// TODO Auto-generated method stub
		setSolde(getSolde()+tauxinteret*getSolde()/100);
		
	}
	@Override
	public String toString() {
		return "CompteEpargne [tauxinteret=" + tauxinteret + ", getSolde()=" + getSolde() + "]";
	}
	
	
}
