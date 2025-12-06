
public class CompteCourant extends CompteBancaire{

	@Override
	public void appliquerInteret() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String toString() {
		return "CompteCourant [getSolde()=" + getSolde() + ", consulterSolde()=" + consulterSolde() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

	public CompteCourant(double solde) {
		super(solde);
	}
	
}
