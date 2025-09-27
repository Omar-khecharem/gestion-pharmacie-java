package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import modele.Medicament;

public class MedicamentDAO {
	private static Connection connection = SingletonConnection.getInstance();

	public void ajouter(Medicament obj) throws SQLException {
		String sql = "INSERT INTO medicament (nom, description, prix, quantite) VALUES (?, ?, ?, ?)";

		PreparedStatement pstmt = connection.prepareStatement(sql);

		pstmt.setString(1, obj.getNom());
		pstmt.setString(2, obj.getDescription());
		pstmt.setDouble(3, obj.getPrix());
		pstmt.setInt(4, obj.getQuantite());

		pstmt.executeUpdate();

	}

	public void modifier(Medicament medicament) throws SQLException {
		String sql = "UPDATE medicament SET nom = ?, prix = ?, quantite = ?, description = ? WHERE id = ?";

		PreparedStatement stmt = connection.prepareStatement(sql);

		stmt.setString(1, medicament.getNom());
		stmt.setDouble(2, medicament.getPrix());
		stmt.setInt(3, medicament.getQuantite());
		stmt.setString(4, medicament.getDescription());
		stmt.setInt(5, medicament.getIdMedicament());
		stmt.executeUpdate();

	}

	public void supprimer(int idMedicament) throws SQLException {
		String sql = "DELETE FROM medicament WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setInt(1, idMedicament);
		stmt.executeUpdate();

	}

	public List<Medicament> getAll() throws SQLException {
		String query = "SELECT * FROM medicament";

		PreparedStatement ps = connection.prepareStatement(query);
		ResultSet rs = ps.executeQuery(query);

		List<Medicament> medicaments = new ArrayList<>();
		while (rs.next()) {
			medicaments.add(new Medicament(rs.getInt("id"), rs.getString("nom"), rs.getString("description"),
					rs.getDouble("prix"), rs.getInt("quantite")));
		}

		return medicaments;
	}

	public Medicament getById(int id) throws SQLException {
		String query = "SELECT * FROM medicament WHERE id = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1, id);
		ResultSet res = ps.executeQuery();

		if (res.next()) {
			return new Medicament(res.getInt("id"), res.getString("nom"), res.getString("description"),
					res.getDouble("prix"), res.getInt("quantite"));
		}

		return null;
	}

	public boolean verifierStockSuffisant(int id, int quantite) throws SQLException {
		Medicament medicament = getById(id);
		if (medicament == null || medicament.getQuantite() < quantite) {
			return false;
		}

		String query = "UPDATE medicament SET quantite = quantite - ? WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(query);
		stmt.setInt(1, quantite);
		stmt.setInt(2, id);
		stmt.executeUpdate();
		return true;

	}

	public void ajouterStock(int id, int quantite) throws SQLException {
		String query = "UPDATE medicament SET quantite = quantite + ? WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(query);
		stmt.setInt(1, quantite);
		stmt.setInt(2, id);
		stmt.executeUpdate();

	}

	public List<Medicament> chercherParNom(String nomRecherche) throws SQLException {
		List<Medicament> medicamentsTrouves = new ArrayList<>();
		String sql = "SELECT * FROM medicament WHERE nom LIKE ?";

		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setString(1, "%" + nomRecherche + "%");
		ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				Medicament medicament = new Medicament(rs.getInt("id"), rs.getString("nom"),
						rs.getString("description"), rs.getDouble("prix"), rs.getInt("quantite"));
				medicamentsTrouves.add(medicament);
			}
		

		return medicamentsTrouves;
	}

	public boolean verifierStockDisponible(int id, int quantite) throws SQLException {
    Medicament medicament = getById(id);
    return medicament != null && medicament.getQuantite() >= quantite;
}

public void retirerStock(int id, int quantite) throws SQLException {
    String query = "UPDATE medicament SET quantite = quantite - ? WHERE id = ? AND quantite >= ?";
    PreparedStatement stmt = connection.prepareStatement(query);
    stmt.setInt(1, quantite);
    stmt.setInt(2, id);
    stmt.setInt(3, quantite);
    stmt.executeUpdate();
}






}
