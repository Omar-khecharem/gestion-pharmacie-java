package dao;

import java.sql.*;
import java.util.*;

import modele.Ordonnance;

public class OrdonnanceDAO {
	private static Connection connection = SingletonConnection.getInstance();


	public void ajouter(Ordonnance o) throws SQLException {

		String sql = "INSERT INTO ordonnance (client_id, date) VALUES (?, ?)";
		PreparedStatement ps = connection.prepareStatement(sql);
		ps.setInt(1, o.getIdClient());
		ps.setString(2, o.getDate());
		ps.executeUpdate();
	}

	public void modifier(Ordonnance ordonnance) throws SQLException {
		String query = "UPDATE ordonnance SET client_id = ?, date = ? WHERE id = ?";

		PreparedStatement stmt = connection.prepareStatement(query);

		stmt.setInt(1, ordonnance.getIdClient());
		stmt.setString(2, ordonnance.getDate());
		stmt.setInt(3, ordonnance.getIdOrdonnance());

		stmt.executeUpdate();
	}

	
	public void supprimer(int m) throws SQLException {
		String query = "DELETE FROM ordonnance WHERE id = ?";

		PreparedStatement stmt = connection.prepareStatement(query);

		stmt.setInt(1, m);

		stmt.executeUpdate();
	}

	public Ordonnance getById(int idOrdonnance) throws SQLException {

		String query = "SELECT * FROM ordonnance WHERE id = ?";
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setInt(1, idOrdonnance);
		ResultSet res = ps.executeQuery();

		if (res.next()) {
			Ordonnance ordonnance = new Ordonnance(res.getInt("id"), res.getInt("client_id"), res.getString("date"));
			return ordonnance;
		}

		return null;
	}


	public List<Ordonnance> getAll() throws SQLException {
		List<Ordonnance> om = new ArrayList<>();

		String query = "select * from ordonnance";

		Statement stmt = connection.prepareStatement(query);
		ResultSet res = stmt.executeQuery(query);
		while (res.next()) {
			Ordonnance o = new Ordonnance(0, 0, null);
			o.setIdClient(res.getInt("client_id"));

			o.setDate(res.getString("date"));
			om.add(o);
		}

		return om;
	}



	public int ajouterEtRetournerID(Ordonnance o) throws SQLException {
		ajouter(o);
		String sql = "SELECT LAST_INSERT_ID()";
		PreparedStatement ps = connection.prepareStatement(sql);
		ResultSet rs = ps.executeQuery();

		if (rs.next()) {
			return rs.getInt(1);
		}

		return 0;
	}

	public int recupererDernierIdOrdonnance() throws SQLException {
		String sql = "SELECT LAST_INSERT_ID()";

		PreparedStatement stmt = connection.prepareStatement(sql);
		ResultSet rs = stmt.executeQuery();
		if (rs.next()) {
			return rs.getInt(1);
		}
		return 0;
	}


}
