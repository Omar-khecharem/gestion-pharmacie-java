package modele;


public class Medicament {

	private int IdMedicament;
	private String nom;
	private String description;

	private int quantite;
	private double prix;

	public Medicament(int IdMedicament, String nom, String description, double prix, int quantite) {

		this.IdMedicament = IdMedicament;
		this.nom = nom;
		this.description = description;
		this.prix = prix;
		this.quantite = quantite;
	}
	
	
	
	

	public int getQuantite() {
		return quantite;
	}

	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}

	public int getIdMedicament() {
		return IdMedicament;
	}

	public void setIdMedicament(int idMedicament) {
		IdMedicament = idMedicament;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}


}
