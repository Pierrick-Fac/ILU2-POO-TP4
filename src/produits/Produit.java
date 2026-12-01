package produits;

public abstract class Produit {
	private String nom;
	private Unite unite;
	
	protected Produit(String nom, Unite unite) {
		this.nom = nom;
		this.unite = unite;
	}
	
	public abstract String decrireProduit();
	
	public String getNom() {
		return nom;
	}
}
