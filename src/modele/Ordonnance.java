package modele;



public class Ordonnance {

	private int idOrdonnance;

	private String date;
	private int idClient;

	public Ordonnance(int idOrdonnance, int idClient, String date) {

		this.idOrdonnance = idOrdonnance;
		this.date = date;
		this.idClient = idClient;
	}



	public int getIdOrdonnance() {
		return idOrdonnance;
	}

	public void setIdOrdonnance(int idOrdonnance) {
		this.idOrdonnance = idOrdonnance;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public int getIdClient() {
		return idClient;
	}

	public void setIdClient(int idClient) {
		this.idClient = idClient;
	}



}
