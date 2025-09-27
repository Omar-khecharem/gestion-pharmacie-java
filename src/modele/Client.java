package modele;

public class Client {
	private int idClient;
	private String nom;
	private String prenom;
	private double credit;
	private String adresse;
	private String telephone;

	
	public Client(int idClient, String nom, String prenom, double credit, String adresse, String telephone) {
	
		this.idClient = idClient;
		this.nom = nom;
		this.prenom = prenom;
		this.credit = credit;
		this.adresse = adresse;
		this.telephone = telephone;
	}
	
	
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public int getIdClient() {
		return idClient;
	}
	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public double getCredit() {
		return credit;
	}
	public void setCredit(double credit) {
		this.credit = credit;
	}
	
	
	
	
}
