package vue;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import modele.Client;
import modele.Medicament;
import modele.Ordonnance;
import modele.OrdonnanceMedicament;
import modele.Utilisateur;
import dao.ClientDAO;
import dao.MedicamentDAO;
import dao.OrdonnanceDAO;
import dao.UtilisateurDAO;
import dao.MedicamentOrdonnanceDAO;

public class InterfacePharmacien {

	private JFrame fenetrePrincipale;
	private JTabbedPane panneauOnglets;
	private JTable tableClients, tableMedicaments, tableOrdonnances;
	private List<Client> listeClients;
	private List<Medicament> listeMedicaments;
	private List<OrdonnanceMedicament> listeMedicamentsOrdonnance;

	public InterfacePharmacien(String nomUtilisateur, String motDePasse) throws SQLException {
		initialiserInterface(nomUtilisateur, motDePasse);
	}


	private void initialiserInterface(String nomUtilisateur, String motDePasse) throws SQLException {
		fenetrePrincipale = new JFrame("Interface Pharmacien");
		fenetrePrincipale.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		fenetrePrincipale.setSize(800, 600);
		fenetrePrincipale.setLocationRelativeTo(null);

		panneauOnglets = new JTabbedPane();

		ajouterOngletClients();
		ajouterOngletMedicaments();
		ajouterOngletOrdonnances();
		ajouterOngletCoordonnee(nomUtilisateur, motDePasse);

		fenetrePrincipale.add(panneauOnglets);
		fenetrePrincipale.setVisible(true);
	}
	//Method 1
	private void ajouterOngletClients() throws SQLException {
		ClientDAO clientDAO = new ClientDAO();
		listeClients = clientDAO.getAll();

		tableClients = new JTable(creerModeleTableClients(listeClients)); // Remplir la table par la liste des clients

		JTextField champRecherche = new JTextField();
		JButton boutonRechercher = new JButton("Rechercher");

		JPanel panneauPrincipal = new JPanel(new BorderLayout());
		JPanel panneauHaut = new JPanel(new BorderLayout());
		

		panneauHaut.add(new JLabel("Recherche : "), BorderLayout.WEST);
		panneauHaut.add(champRecherche, BorderLayout.CENTER);
		panneauHaut.add(boutonRechercher, BorderLayout.LINE_END);
		
		
		panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);
		panneauPrincipal.add(new JScrollPane(tableClients), BorderLayout.CENTER);

		panneauOnglets.addTab("Clients", panneauPrincipal);

		boutonRechercher.addActionListener(e -> {
			String texteRecherche = champRecherche.getText().trim().toLowerCase();

			try {
				List<Client> resultats = clientDAO.chercherParNom(texteRecherche);
				tableClients.setModel(creerModeleTableClients(resultats));
			} catch (SQLException ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + ex.getMessage(), "Erreur",
						JOptionPane.ERROR_MESSAGE);
			}
		});

	}
	//Method 2
	private void ajouterOngletMedicaments() throws SQLException {
		MedicamentDAO medicamentDAO = new MedicamentDAO();
		listeMedicaments = medicamentDAO.getAll();
		JPanel panneauPrincipal = new JPanel(new BorderLayout());
		JPanel panneauHaut = new JPanel();
		tableMedicaments = new JTable(creerModeleTableMedicaments(listeMedicaments));

		JTextField champRecherche = new JTextField();
		JButton boutonRechercher = new JButton("Rechercher");

		
		
		panneauHaut.setLayout(new BoxLayout(panneauHaut, BoxLayout.X_AXIS));
		panneauHaut.add(new JLabel("Recherche : "));
		panneauHaut.add(champRecherche);
		panneauHaut.add(boutonRechercher);

		JScrollPane scrollPane = new JScrollPane(tableMedicaments);

		
		panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);
		panneauPrincipal.add(scrollPane, BorderLayout.CENTER);
		panneauOnglets.addTab("Médicaments", panneauPrincipal);
		
		boutonRechercher.addActionListener(e -> {
			String texteRecherche = champRecherche.getText().trim();

			try {
				List<Medicament> resultats = medicamentDAO.chercherParNom(texteRecherche);
				tableMedicaments.setModel(creerModeleTableMedicaments(resultats));
			} catch (SQLException ex) {
				ex.printStackTrace();
				JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + ex.getMessage(), "Erreur",
						JOptionPane.ERROR_MESSAGE);
			}
		});

	
	}
	//Method 3
	private void ajouterOngletOrdonnances() throws SQLException {
		MedicamentOrdonnanceDAO medicamentOrdonnanceDAO = new MedicamentOrdonnanceDAO();
		OrdonnanceDAO ordonnanceDAO = new OrdonnanceDAO();
		listeMedicamentsOrdonnance = medicamentOrdonnanceDAO.getAll();

		tableOrdonnances = new JTable(creerModeleTableOrdonnances(listeMedicamentsOrdonnance));

		JButton boutonAjouter = new JButton("Ajouter");
		JButton boutonModifier = new JButton("Modifier");
		JButton boutonSupprimer = new JButton("Supprimer");
		JPanel panneauBoutons = new JPanel();
		panneauBoutons.add(boutonAjouter);
		panneauBoutons.add(boutonModifier);
		panneauBoutons.add(boutonSupprimer);

		JPanel panneauPrincipal = new JPanel(new BorderLayout());

		panneauPrincipal.add(new JScrollPane(tableOrdonnances), BorderLayout.CENTER); //Je met le tableau dans JScrollPanel
		panneauPrincipal.add(panneauBoutons, BorderLayout.SOUTH);
		boutonAjouter.addActionListener(e -> {
			try {
				ajouterOrdonnance(tableOrdonnances, ordonnanceDAO, medicamentOrdonnanceDAO);
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		});

		boutonModifier.addActionListener(e -> {
			try {
				modifierOrdonnance(tableOrdonnances, ordonnanceDAO, medicamentOrdonnanceDAO);
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		});

		boutonSupprimer.addActionListener(e -> {
			try {
				supprimerOrdonnance(tableOrdonnances, ordonnanceDAO, medicamentOrdonnanceDAO);
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		});

	

		panneauOnglets.addTab("Ordonnances", panneauPrincipal);
	}
	//Method 4
	private void ajouterOngletCoordonnee(String nomUtilisateur, String motDePasse) throws SQLException {

		UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

		Utilisateur utilisateur = utilisateurDAO.getAllInformations(nomUtilisateur, motDePasse);

		JPanel panneauProfil = new JPanel(new BorderLayout());
		panneauProfil.setBackground(Color.WHITE);

		JPanel contenuProfil = new JPanel();
		contenuProfil.setLayout(new BoxLayout(contenuProfil, BoxLayout.Y_AXIS));
		contenuProfil.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
		contenuProfil.setBackground(Color.WHITE);

		String[][] infos = { 
				{ "Nom :", utilisateur.getNom() },
				{ "Prénom :", utilisateur.getPrenom() },
				{ "Email :", utilisateur.getEmail() }, 
				{ "Téléphone :", utilisateur.getTelephone() } };

		for (String[] info : infos) {
			JPanel ligne = new JPanel(new BorderLayout(10, 10));
			ligne.setMaximumSize(new Dimension(500, 40));
			ligne.setBackground(Color.WHITE);

			JLabel label = new JLabel(info[0]);
			label.setFont(new Font("Segoe UI", Font.BOLD, 13));
			label.setPreferredSize(new Dimension(100, 30));
			label.setForeground(new Color(60, 60, 60));

			JTextField champ = new JTextField(info[1]);
			champ.setEditable(false);
			champ.setFont(new Font("Segoe UI", Font.PLAIN, 13));
			champ.setBackground(new Color(245, 245, 245));
			champ.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)),
					BorderFactory.createEmptyBorder(5, 8, 5, 8)));

			ligne.add(label, BorderLayout.WEST);
			ligne.add(champ, BorderLayout.CENTER);
			contenuProfil.add(ligne);
			contenuProfil.add(Box.createVerticalStrut(15));

		}

		panneauProfil.add(contenuProfil, BorderLayout.CENTER);
		panneauOnglets.addTab("Coordonnées", panneauProfil);
	}
	//Used Per Method 3
	private void ajouterOrdonnance(JTable tableOrdonnances, OrdonnanceDAO ordonnanceDAO,
		MedicamentOrdonnanceDAO medicamentOrdonnanceDAO) throws SQLException {
		JFrame fenetreAjout = new JFrame("Ajouter une ordonnance");
		fenetreAjout.setSize(700, 550);
		fenetreAjout.setLayout(new BorderLayout());
		fenetreAjout.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		fenetreAjout.getContentPane().setBackground(Color.WHITE);

		ClientDAO clientDAO = new ClientDAO();
		MedicamentDAO medicamentDAO = new MedicamentDAO();

		JTextField champRechercheClient = new JTextField();
		JButton boutonRechercheClient = new JButton("Rechercher Client");

		JTextField champRechercheMedicament = new JTextField();
		JButton boutonRechercheMedicament = new JButton("Rechercher Médicament");

		JPanel panneauRecherche = new JPanel(new GridLayout(2, 3, 10, 10));
		panneauRecherche.setBackground(Color.WHITE);
		panneauRecherche.add(new JLabel("Recherche Client :"));
		panneauRecherche.add(champRechercheClient);
		panneauRecherche.add(boutonRechercheClient);
		panneauRecherche.add(new JLabel("Recherche Médicament :"));
		panneauRecherche.add(champRechercheMedicament);
		panneauRecherche.add(boutonRechercheMedicament);
		fenetreAjout.add(panneauRecherche, BorderLayout.NORTH);

		String[] colonnesClient = { "ID", "Nom", "Prénom", "Credit" };
		DefaultTableModel modeleClients = new DefaultTableModel(colonnesClient, 0);
		JTable tableClients = new JTable(modeleClients);
		JScrollPane scrollClients = new JScrollPane(tableClients);

		String[] colonnesMedicament = { "ID", "Nom", "Prix", "Quantité en stock" };
		DefaultTableModel modeleMedicaments = new DefaultTableModel(colonnesMedicament, 0);
		JTable tableMedicaments = new JTable(modeleMedicaments);
		JScrollPane scrollMedicaments = new JScrollPane(tableMedicaments);
		
		JPanel panneauCentral = new JPanel(new GridLayout(1, 2, 10, 10));
		panneauCentral.setBackground(Color.WHITE);
		panneauCentral.add(scrollClients);
		panneauCentral.add(scrollMedicaments);
		fenetreAjout.add(panneauCentral, BorderLayout.CENTER);

		JPanel panneauBas = new JPanel(new GridLayout(4, 2, 10, 10));
		panneauBas.setBackground(Color.WHITE);

		JTextField champQuantite = new JTextField();
		JTextField champDate = new JTextField();
		JButton boutonDateAujourdhui = new JButton("Date d'aujourd'hui");

		boutonDateAujourdhui.addActionListener(e -> {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			champDate.setText(sdf.format(new Date()));
		});

		JButton boutonAjouter = new JButton("Ajouter Ordonnance");
		
		panneauBas.add(new JLabel("Quantité :"));
		panneauBas.add(champQuantite);
		panneauBas.add(new JLabel("Date (AAAA-MM-JJ) :"));
		panneauBas.add(champDate);
		panneauBas.add(boutonDateAujourdhui);
		panneauBas.add(boutonAjouter);
		fenetreAjout.add(panneauBas, BorderLayout.SOUTH);

		fenetreAjout.setLocationRelativeTo(null);
		fenetreAjout.setVisible(true);
		
		
		
//Importation des elements de la base 
		for (Client c : clientDAO.getAll()) {
			modeleClients.addRow(new Object[] { c.getIdClient(), c.getNom(), c.getPrenom(), c.getCredit() });
		}
		for (Medicament m : medicamentDAO.getAll()) {
			modeleMedicaments.addRow(new Object[] { m.getIdMedicament(), m.getNom(), m.getPrix(), m.getQuantite() });
		}

		boutonRechercheClient.addActionListener(e -> {
			try {
				modeleClients.setRowCount(0);
				for (Client c : clientDAO.chercherParNom(champRechercheClient.getText().trim())) {
					modeleClients.addRow(new Object[] { c.getIdClient(), c.getNom(), c.getPrenom(), c.getCredit() });
				}
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(fenetreAjout, "Erreur recherche client : " + ex.getMessage());
			}
		});

		boutonRechercheMedicament.addActionListener(e -> {
			try {
				modeleMedicaments.setRowCount(0);
				for (Medicament m : medicamentDAO.chercherParNom(champRechercheMedicament.getText().trim())) {
					modeleMedicaments
							.addRow(new Object[] { m.getIdMedicament(), m.getNom(), m.getPrix(), m.getQuantite() });
				}
			} catch (Exception ex) {
				JOptionPane.showMessageDialog(fenetreAjout, "Erreur recherche médicament : " + ex.getMessage());
			}
		});

		
		
		boutonAjouter.addActionListener(e -> {
			try {
				int ligneClient = tableClients.getSelectedRow();
				int ligneMedicament = tableMedicaments.getSelectedRow();

				if (ligneClient == -1 || ligneMedicament == -1) {
					JOptionPane.showMessageDialog(fenetreAjout, "Veuillez sélectionner un client et un médicament !");
					return;
				}

				int idClient = (int) tableClients.getValueAt(ligneClient, 0);
				int idMedicament = (int) tableMedicaments.getValueAt(ligneMedicament, 0);
				int quantite = Integer.parseInt(champQuantite.getText().trim());
				String date = champDate.getText().trim();

				
				
				if (quantite<0 ) {
					
					JOptionPane.showMessageDialog(fenetreAjout, "La Quantite ne peut pas etre negatif !");
					return;
			
				}
				
				if (!medicamentDAO.verifierStockSuffisant(idMedicament, quantite)) { // Soustraire la qtte vendu de la
																						// base
					JOptionPane.showMessageDialog(fenetreAjout, "Stock insuffisant !");
					return;
				}

				Object[] options = { "Espèce", "Crédit" };
				int choix = JOptionPane.showOptionDialog(fenetreAjout, "Mode de paiement :", "Paiement",
						JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

				if (choix == 1) {
					double prixTotal = medicamentDAO.getById(idMedicament).getPrix() * quantite;
					clientDAO.ajouterCredit(idClient, prixTotal);
				}

				if (choix == -1) {
					JOptionPane.showMessageDialog(fenetreAjout, "Ajout annulé : aucun mode de paiement sélectionné.");
					return;
				}

				Ordonnance ordonnance = new Ordonnance(0, idClient, date);
				int idOrdonnance = ordonnanceDAO.ajouterEtRetournerID(ordonnance);
 
				medicamentOrdonnanceDAO.ajouter(new OrdonnanceMedicament(idOrdonnance, idMedicament, quantite));

				modeleMedicaments.setRowCount(0);
				for (Medicament m : medicamentDAO.getAll()) {
					modeleMedicaments
							.addRow(new Object[] { m.getIdMedicament(), m.getNom(), m.getPrix(), m.getQuantite() });
				}
				modeleClients.setRowCount(0);
				for (Client m : clientDAO.getAll()) {
					modeleClients.addRow(new Object[] { m.getIdClient(), m.getNom(), m.getPrenom(), m.getCredit() });
				}

				tableOrdonnances.setModel(creerModeleTableOrdonnances(medicamentOrdonnanceDAO.getAll()));
				JOptionPane.showMessageDialog(fenetreAjout, "Ordonnance ajoutée avec succès !");
				rafraichirTableMedicaments();
				rafraichirTableClients();

			} catch (Exception ex) {
				JOptionPane.showMessageDialog(fenetreAjout, "Erreur : " + ex.getMessage());
			}
		});

	
	}
	//Used Per Method 3
	private void modifierOrdonnance(JTable tableOrdonnances, OrdonnanceDAO ordonnanceDAO,
		MedicamentOrdonnanceDAO medicamentOrdonnanceDAO) throws SQLException {
		int ligneSelectionnee = tableOrdonnances.getSelectedRow();
		if (ligneSelectionnee == -1) {
			JOptionPane.showMessageDialog(null, "Veuillez sélectionner une ordonnance à modifier !");
			return;
		}

		int idOrdonnance = (int) tableOrdonnances.getValueAt(ligneSelectionnee, 0);
		Ordonnance ordonnance = ordonnanceDAO.getById(idOrdonnance);
		int idClient = ordonnance.getIdClient();

		ClientDAO clientDAO = new ClientDAO();
		MedicamentDAO medicamentDAO = new MedicamentDAO();

		Client client = clientDAO.getById(idClient);
		OrdonnanceMedicament medicamentOrdonnance = medicamentOrdonnanceDAO.getById(idOrdonnance);
		Medicament medicament = medicamentDAO.getById(medicamentOrdonnance.getIdMedicament());

		JTextField champQuantite = new JTextField();
		JTextField champDate = new JTextField();
		JButton boutonAujourdHui = new JButton("Aujourd'hui");
		boutonAujourdHui.addActionListener(e -> {
			LocalDate today = LocalDate.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			champDate.setText(today.format(formatter));
		});

		JPanel panel = new JPanel(new GridLayout(0, 1));
		panel.add(new JLabel("Client N°" + idClient + " : " + client.getPrenom() + " " + client.getNom()));
		panel.add(new JLabel("ID Médicament : " + medicament.getIdMedicament() + " : " + medicament.getNom()));
		panel.add(new JLabel("Quantité :"));
		panel.add(champQuantite);
		panel.add(new JLabel("Date (AAAA-MM-JJ) :"));
		panel.add(champDate);
		panel.add(boutonAujourdHui);

		int choix = JOptionPane.showConfirmDialog(null, panel, "Modifier une ordonnance", JOptionPane.OK_CANCEL_OPTION);
		if (choix == JOptionPane.OK_OPTION) {
			try {
				int nouvelleQuantite = Integer.parseInt(champQuantite.getText().trim());
				String date = champDate.getText().trim();
				int ancienneQuantite = (int) tableOrdonnances.getValueAt(ligneSelectionnee, 3);
				int difference = nouvelleQuantite - ancienneQuantite;

				if (nouvelleQuantite < 0) {
					JOptionPane.showMessageDialog(null, "La quantité ne peut pas être négative.", "Erreur",
							JOptionPane.ERROR_MESSAGE);
					return;
				}


				medicamentDAO.ajouterStock(medicament.getIdMedicament(), ancienneQuantite);


				if (!medicamentDAO.verifierStockDisponible(medicament.getIdMedicament(), nouvelleQuantite)) {
					JOptionPane.showMessageDialog(null, "Stock insuffisant pour cette modification.", "Erreur de stock",
							JOptionPane.ERROR_MESSAGE);

					medicamentDAO.retirerStock(medicament.getIdMedicament(), ancienneQuantite);
					return;
				}


				medicamentDAO.retirerStock(medicament.getIdMedicament(), nouvelleQuantite);


				Object[] optionsPaiement = { "Espèce", "Crédit" };
				int choixPaiement = JOptionPane.showOptionDialog(null, "Mode de paiement :", "Paiement",
						JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, optionsPaiement,
						optionsPaiement[0]);

				if (choixPaiement == 1) {
					double prixTotal = medicament.getPrix() * difference;

					if (difference > 0) {
						clientDAO.ajouterCredit(idClient, prixTotal);
					} else if (difference < 0) {
						double creditActuel = client.getCredit();
						if (creditActuel < Math.abs(prixTotal)) {
							JOptionPane.showMessageDialog(null, "Le client n’a pas assez de crédit à déduire.",
									"Erreur de crédit", JOptionPane.ERROR_MESSAGE);
							
							medicamentDAO.ajouterStock(medicament.getIdMedicament(), nouvelleQuantite);
							medicamentDAO.retirerStock(medicament.getIdMedicament(), ancienneQuantite);
							return;
						}
						clientDAO.deduireCredit(idClient, Math.abs(prixTotal));
					}
				}

				ordonnance.setDate(date);
				ordonnanceDAO.modifier(ordonnance);

				medicamentOrdonnance.setQuantite(nouvelleQuantite);
				medicamentOrdonnanceDAO.modifier(medicamentOrdonnance);

				rafraichirTableMedicaments();
				rafraichirTableClients();
				tableOrdonnances.setModel(creerModeleTableOrdonnances(medicamentOrdonnanceDAO.getAll()));

				JOptionPane.showMessageDialog(null, "Ordonnance modifiée avec succès !");
			} catch (NumberFormatException ex) {
				JOptionPane.showMessageDialog(null, "Veuillez entrer une quantité valide (nombre entier).",
						"Erreur de saisie", JOptionPane.ERROR_MESSAGE);
			} catch (SQLException ex) {
				JOptionPane.showMessageDialog(null, "Erreur SQL : " + ex.getMessage(), "Erreur",
						JOptionPane.ERROR_MESSAGE);
			}
		}
	}
	//Used Per Method 3
	private void supprimerOrdonnance(JTable tableOrdonnances, OrdonnanceDAO ordonnanceDAO,
		MedicamentOrdonnanceDAO medicamentOrdonnanceDAO) throws SQLException {
		int ligneSelectionnee = tableOrdonnances.getSelectedRow();

		if (ligneSelectionnee == -1) {
			JOptionPane.showMessageDialog(null, "Veuillez sélectionner une ordonnance !");
			return;
		}

		int idOrdonnance = (int) tableOrdonnances.getValueAt(ligneSelectionnee, 0);

		int confirmation = JOptionPane.showConfirmDialog(null, "Supprimer cette ordonnance ?", "Confirmation",
				JOptionPane.YES_NO_OPTION);

		if (confirmation == JOptionPane.YES_OPTION) {
			medicamentOrdonnanceDAO.supprimer(idOrdonnance);
			ordonnanceDAO.supprimer(idOrdonnance);

			tableOrdonnances.setModel(creerModeleTableOrdonnances(medicamentOrdonnanceDAO.getAll()));

			JOptionPane.showMessageDialog(null, "Ordonnance supprimée avec succès !");
		}
	}
	//Used Per Method 1
	private TableModel creerModeleTableClients(List<Client> clients) {
		String[] colonnes = { "ID", "Nom", "Prénom", "Téléphone", "Adresse", "Crédit" };

		Object[][] donnees = new Object[clients.size()][6];

		for (int i = 0; i < clients.size(); i++) {
			Client client = clients.get(i);
			donnees[i][0] = client.getIdClient();
			donnees[i][1] = client.getNom();
			donnees[i][2] = client.getPrenom();
			donnees[i][3] = client.getTelephone();
			donnees[i][4] = client.getAdresse();
			donnees[i][5] = client.getCredit();
		}
		return new DefaultTableModel(donnees, colonnes);
	}
	//Used Per Method 2
	private TableModel creerModeleTableMedicaments(List<Medicament> medicaments) {
		String[] colonnes = { "Référence", "Nom", "Description", "Prix", "Quantité disponible" };
		Object[][] donnees = new Object[medicaments.size()][5];

		for (int i = 0; i < medicaments.size(); i++) {
			Medicament medicament = medicaments.get(i);
			donnees[i][0] = medicament.getIdMedicament();
			donnees[i][1] = medicament.getNom();
			donnees[i][2] = medicament.getDescription();
			donnees[i][3] = medicament.getPrix();
			donnees[i][4] = medicament.getQuantite();
		}
		return new DefaultTableModel(donnees, colonnes);
	}
	//Used Per Method 3
	private TableModel creerModeleTableOrdonnances(List<OrdonnanceMedicament> ordonnancesMedicaments)
			throws SQLException {
		String[] colonnes = { "ID", "Nom", "Médicament", "Quantité", "Date" };
		Object[][] donnees = new Object[ordonnancesMedicaments.size()][5];

		for (int i = 0; i < ordonnancesMedicaments.size(); i++) {
			OrdonnanceMedicament ordonnanceMedicament = ordonnancesMedicaments.get(i);
			MedicamentDAO medicamentDAO = new MedicamentDAO();
			ClientDAO clientDAO = new ClientDAO();
			OrdonnanceDAO ordonnanceDAO = new OrdonnanceDAO();

			Medicament medicament = medicamentDAO.getById(ordonnanceMedicament.getIdMedicament());
			int idClient = ordonnanceDAO.getById(ordonnanceMedicament.getIdOrdonnance()).getIdClient();
			Client client = clientDAO.getById(idClient);

			donnees[i][0] = ordonnanceMedicament.getIdOrdonnance();
			donnees[i][1] = client.getPrenom() + " " + client.getNom();
			donnees[i][2] = medicament.getNom();
			donnees[i][3] = ordonnanceMedicament.getQuantite();
			donnees[i][4] = ordonnanceDAO.getById(ordonnanceMedicament.getIdOrdonnance()).getDate();
		}
		return new DefaultTableModel(donnees, colonnes);
	}

	private void rafraichirTableMedicaments() {
		try {
			MedicamentDAO medicamentDAO = new MedicamentDAO();
			List<Medicament> listeMedicaments = medicamentDAO.getAll();
			tableMedicaments.setModel(creerModeleTableMedicaments(listeMedicaments));
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Erreur lors de l'actualisation des médicaments : " + e.getMessage());
		}
	}

	private void rafraichirTableClients() {
		try {
			ClientDAO clientDAO = new ClientDAO();
			List<Client> listeClients = clientDAO.getAll();
			tableClients.setModel(creerModeleTableClients(listeClients));
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Erreur lors de l'actualisation des clients : " + e.getMessage());
		}
	}
	
}