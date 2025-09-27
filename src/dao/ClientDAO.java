package dao;

import java.sql.*;
import java.util.*;
import modele.Client;

public class ClientDAO {

	private static Connection connection = SingletonConnection.getInstance();

	public void ajouter(Client client) throws SQLException {
		String sql = "INSERT INTO client (nom, prenom, telephone, adresse, credit) VALUES (?, ?, ?, ?, ?)";
		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setString(1, client.getNom());
		stmt.setString(2, client.getPrenom());
		stmt.setString(3, client.getTelephone());
		stmt.setString(4, client.getAdresse());
		stmt.setDouble(5, client.getCredit());
		stmt.executeUpdate();
	}

	public void supprimer(int idClient) throws SQLException {
		String sql = "DELETE FROM client WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setInt(1, idClient);
		stmt.executeUpdate();
	}

	public void modifier(Client client) throws SQLException {
		String sql = "UPDATE client SET nom = ?, prenom = ?, telephone = ?, adresse = ?, credit = ? WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setString(1, client.getNom());
		stmt.setString(2, client.getPrenom());
		stmt.setString(3, client.getTelephone());
		stmt.setString(4, client.getAdresse());
		stmt.setDouble(5, client.getCredit());
		stmt.setInt(6, client.getIdClient());
		stmt.executeUpdate();
	}

	public List<Client> getAll() throws SQLException {
		String query = "SELECT * FROM client";
		PreparedStatement ps = connection.prepareStatement(query);
		ResultSet rs = ps.executeQuery(query);

		List<Client> clients = new ArrayList<>();
		while (rs.next()) {
			clients.add(new Client(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getDouble("credit"),
					rs.getString("adresse"), rs.getString("telephone")));
		}

		return clients;
	}

	public Client getById(int idClient) throws SQLException {

		String query = "SELECT * FROM client WHERE id = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1, idClient);
		ResultSet res = ps.executeQuery();

		if (res.next()) {
			return new Client(res.getInt("id"), res.getString("nom"), res.getString("prenom"), res.getDouble("credit"),

					res.getString("adresse"), res.getString("telephone"));
		}

		return null;
	}

	public void ajouterCredit(int idClient, double montant) throws SQLException {

		String sql = "UPDATE client SET credit = credit + ? WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setDouble(1, montant);
		stmt.setInt(2, idClient);
		stmt.executeUpdate();
	}

	public void deduireCredit(int idClient, double montantASupprimer) throws SQLException {
		
		String sql = "UPDATE client SET credit = credit - ? WHERE id = ?";
		PreparedStatement stmt = connection.prepareStatement(sql);
		stmt.setDouble(1, montantASupprimer);
		stmt.setInt(2, idClient);
		stmt.executeUpdate();

	}

	public List<Client> chercherParNom(String nomRecherche) throws SQLException {
		List<Client> clientsTrouves = new ArrayList<>();
		String sql = "SELECT * FROM client WHERE nom LIKE ? or prenom LIKE ?";
		PreparedStatement stmt = connection.prepareStatement(sql);

		stmt.setString(1, "%" + nomRecherche + "%");
		stmt.setString(2, "%" + nomRecherche + "%");
		ResultSet rs = stmt.executeQuery();
		while (rs.next()) {
			Client client = new Client(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
					rs.getDouble("credit"), rs.getString("adresse"), rs.getString("telephone"));
			clientsTrouves.add(client);
		}

		return clientsTrouves;
	}

	public int getIdClientParNom(String nom) throws SQLException {
	    String sql = "SELECT id FROM client WHERE nom = ?";
	    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
	        stmt.setString(1, nom.toLowerCase());
	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt("id");
	            } else {
	                throw new SQLException("Client non trouvé : " + nom);
	            }
	        }
	    }
	}



}
