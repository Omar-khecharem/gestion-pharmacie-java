package dao;

import modele.OrdonnanceMedicament;

import java.sql.*;
import java.util.*;

public class MedicamentOrdonnanceDAO {

	private static Connection connection = SingletonConnection.getInstance();

	public void ajouter(OrdonnanceMedicament m) throws SQLException {
		String query = "INSERT INTO medicament_ordonnance (ordonnance_id, medicament_id, quantite) VALUES (?, ?, ?)";

		PreparedStatement stmt = connection.prepareStatement(query);

		stmt.setInt(1, m.getIdOrdonnance());

		stmt.setInt(2, m.getIdMedicament());
		stmt.setInt(3, m.getQuantite());
		stmt.executeUpdate();
	}

	public void modifier(OrdonnanceMedicament medicamentOrdonnance) throws SQLException {
		String query = "UPDATE medicament_ordonnance SET quantite = ? WHERE ordonnance_id = ? AND medicament_id = ?";

		PreparedStatement stmt = connection.prepareStatement(query);

		stmt.setInt(1, medicamentOrdonnance.getQuantite());
		stmt.setInt(2, medicamentOrdonnance.getIdOrdonnance());
		stmt.setInt(3, medicamentOrdonnance.getIdMedicament());

		stmt.executeUpdate();
	}

	public void supprimer(int idOrdonnance) throws SQLException {
		String query = "DELETE FROM medicament_ordonnance WHERE ordonnance_id = ?";
		PreparedStatement stmt = connection.prepareStatement(query);
		stmt.setInt(1, idOrdonnance);
		stmt.executeUpdate();

	}

	public List<OrdonnanceMedicament> getAll() throws SQLException {
		List<OrdonnanceMedicament> ListeOrdonnanceMedicament = new ArrayList<>();

		String query = "select * from medicament_ordonnance";

		PreparedStatement stmt = connection.prepareStatement(query);
		ResultSet res = stmt.executeQuery();
		while (res.next()) {
			OrdonnanceMedicament ordonnancemedicament = new OrdonnanceMedicament(0, 0, 0);
			ordonnancemedicament.setIdOrdonnance(res.getInt("ordonnance_id"));
			ordonnancemedicament.setIdMedicament(res.getInt("medicament_id"));
			ordonnancemedicament.setQuantite(res.getInt("quantite"));
			ListeOrdonnanceMedicament.add(ordonnancemedicament);
		}

		return ListeOrdonnanceMedicament;
	}

	public OrdonnanceMedicament getById(int idOrdonnance) throws SQLException {
		Connection connection = SingletonConnection.getInstance();
		String query = "SELECT * FROM medicament_ordonnance WHERE ordonnance_id = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1, idOrdonnance);
		ResultSet res = ps.executeQuery();

		if (res.next()) {

			return new OrdonnanceMedicament(idOrdonnance, res.getInt("medicament_id"), 0);

		}
		return null;

	}

	public int getQuantite(int idOrdonnance, int idMedicament) throws SQLException {
		String query = "SELECT quantite FROM medicament_ordonnance WHERE ordonnance_id = ? AND medicament_id = ?";

		PreparedStatement stmt = connection.prepareStatement(query);

		stmt.setInt(1, idOrdonnance);
		stmt.setInt(2, idMedicament);

		ResultSet res = stmt.executeQuery();
		if (res.next()) {
			return res.getInt("quantite");
		}

		return 0;
	}

	public void modifierLaQuantite(OrdonnanceMedicament m, String nouvelleValeur) throws SQLException {
		String query = "UPDATE medicament_ordonnance SET quantite = ? WHERE ordonnance_id = ? AND medicament_id = ?";

		PreparedStatement stmt = connection.prepareStatement(query);

		stmt.setInt(1, Integer.parseInt(nouvelleValeur));
		stmt.setInt(2, m.getIdOrdonnance());
		stmt.setInt(3, m.getIdMedicament());
		stmt.executeUpdate();

	}

	public List<OrdonnanceMedicament> getParClientId(int idClient) throws SQLException {
	    String sql = "SELECT * FROM medicament_ordonnance mo , ordonnance o where mo.ordonnance_id=o.id and client_id=? ";
	    PreparedStatement stmt = connection.prepareStatement(sql);
	    stmt.setInt(1, idClient);
	    ResultSet rs = stmt.executeQuery();

	    List<OrdonnanceMedicament> liste = new ArrayList<>();
	    while (rs.next()) {
	        liste.add(new OrdonnanceMedicament(
	            rs.getInt("ordonnance_id"),
	            rs.getInt("medicament_id"),
	            rs.getInt("quantite")
	        ));
	    }
	    return liste;
	}


	





}
