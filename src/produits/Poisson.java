package produits;

public class Poisson extends Produit {
	private String date;
	
	public Poisson(String nom, Unite unite, String date) {
		super(nom, unite);
		this.date = date;
	}
	
	@Override
	public String decrireProduit() {
		return "poisson";
	}
}
