package modele;

public class OrdonnanceMedicament {
	
	private int idOrdonnance;
	private int idMedicament;

	private int quantite;
	public OrdonnanceMedicament(int idOrdonnance, int idMedicament,int quantite) {

	
		this.idOrdonnance = idOrdonnance;
		this.idMedicament = idMedicament;
		this.quantite = quantite;
	}
	
	public int getIdOrdonnance() {
		return idOrdonnance;
	}
	public void setIdOrdonnance(int idOrdonnance) {
		this.idOrdonnance = idOrdonnance;
	}
	public int getIdMedicament() {
		return idMedicament;
	}
	public void setIdMedicament(int idMedicament) {
		this.idMedicament = idMedicament;
	}

	public int getQuantite() {
		return quantite;
	}
	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}


	
	
	
}
