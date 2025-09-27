package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import modele.Utilisateur;

public class UtilisateurDAO {

	private static Connection connection = SingletonConnection.getInstance();


	public void ajouter(Utilisateur obj) throws SQLException {

		String s = "INSERT INTO Utilisateur (nom, prenom, role, email, telephone,login, password ) VALUES (?, ?, ?, ?, ?, ?, ?)";

		PreparedStatement ps = connection.prepareStatement(s);

		ps.setString(1, obj.getNom());
		ps.setString(2, obj.getPrenom());
		ps.setString(3, obj.getRole());
		ps.setString(4, obj.getEmail());
		ps.setString(5, obj.getTelephone());
		ps.setString(6, obj.getUsername());
		ps.setString(7, obj.getPassowrd());

		ps.executeUpdate();
		ps.close();
	}


	public void supprimer(int id) throws SQLException {

		String query = "DELETE FROM Utilisateur WHERE id = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1, id);
		ps.executeUpdate();
		ps.close();
	}

	public void modifier(Utilisateur obj) throws SQLException {

		String sql = "UPDATE Utilisateur SET nom = ?, prenom = ?, role = ?, email = ?, telephone = ? WHERE id = ?";
		PreparedStatement ps = connection.prepareStatement(sql);

		ps.setString(1, obj.getNom());
		ps.setString(2, obj.getPrenom());
		ps.setString(3, obj.getRole());
		ps.setString(4, obj.getEmail());
		ps.setString(5, obj.getTelephone());
		ps.setInt(6, obj.getId());

		ps.executeUpdate();
		ps.close();
	}

	
	public List<Utilisateur> getAll() throws SQLException {
		List<Utilisateur> utilisateurs = new ArrayList<>();

		String sql = "SELECT * FROM Utilisateur";
		PreparedStatement ps = connection.prepareStatement(sql);

		ResultSet rs = ps.executeQuery(sql);

		while (rs.next()) {
			Utilisateur user = new Utilisateur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
					rs.getString("role"), rs.getString("email"), rs.getString("telephone"), rs.getString("password"),
					rs.getString("login"));
			utilisateurs.add(user);
		}
		rs.close();
		ps.close();
		return utilisateurs;
	}

	public Utilisateur getById(int id) throws SQLException {

		String query = "SELECT * FROM utilisateur WHERE id=?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1, id);
		ResultSet rs = ps.executeQuery();

		Utilisateur user = null;

		if (rs.next()) {
			user = new Utilisateur(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"), rs.getString("role"),
					rs.getString("email"), rs.getString("telephone"), rs.getString("password"), rs.getString("login"));
		}

		ps.close();
		return user;
	}

	

	public Utilisateur getAllInformations(String username, String motDePasse) throws SQLException {

		String query = "SELECT * FROM utilisateur WHERE login=? AND password=?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, username);
		ps.setString(2, motDePasse);
		ResultSet rs = ps.executeQuery();

		Utilisateur user = null;

		if (rs.next()) {

			int userId = rs.getInt("id");

			user = getById(userId);
		}
		ps.close();
		return user;
	}

	public boolean verifierMotDePasse(String username, String motDePasse) throws SQLException {

		String query = "SELECT password FROM Utilisateur WHERE login = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, username);

		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			String pass = rs.getString("password");
			return pass.equals(motDePasse);
		}
		rs.close();
		ps.close();
		return false;
	}

	public String verifierRole(String username) throws SQLException {

		String query = "SELECT role FROM Utilisateur WHERE login = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, username);

		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			return rs.getString("role");
		}

		rs.close();
		ps.close();
		return null;
	}

	

}
