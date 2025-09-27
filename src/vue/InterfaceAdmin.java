package vue;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

import modele.Client;
import modele.Medicament;
import modele.Utilisateur;
import dao.ClientDAO;
import dao.MedicamentDAO;
import dao.UtilisateurDAO;

public class InterfaceAdmin {

    private JFrame fenetrePrincipale;
    private JTabbedPane panneauOnglets;
    private List<Client> listeClients;
    private List<Medicament> listeMedicaments;
    private JTable tableClients;
    private JTable tableMedicaments;

    public InterfaceAdmin(String nomUtilisateur, String motDePasse) throws SQLException {
        initialiserInterface(nomUtilisateur, motDePasse);
    }

    private void initialiserInterface(String nomUtilisateur, String motDePasse) throws SQLException {
        fenetrePrincipale = new JFrame("Interface Administrateur");
        fenetrePrincipale.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetrePrincipale.setSize(800, 600);
        fenetrePrincipale.setLocationRelativeTo(null);

        panneauOnglets = new JTabbedPane();

        ajouterOngletClients();
        ajouterOngletMedicaments();
        ajouterOngletProfil(nomUtilisateur, motDePasse);

        fenetrePrincipale.add(panneauOnglets);
        fenetrePrincipale.setVisible(true);
    }
    
     private void ajouterOngletClients() throws SQLException {
        ClientDAO clientDAO = new ClientDAO();
        listeClients = clientDAO.getAll();

        tableClients = new JTable(creerModeleTableClients(listeClients));

        JTextField champRecherche = new JTextField();
        JButton boutonRechercher = new JButton("Rechercher");
       
        JButton boutonAjouter = new JButton("Ajouter");
        JButton boutonModifier = new JButton("Modifier");
        JButton boutonSupprimer = new JButton("Supprimer");

        JPanel panneauPrincipal = new JPanel(new BorderLayout());
        JPanel panneauHaut = new JPanel(new BorderLayout());
        JPanel panneauBas = new JPanel();
        JPanel panneauBoutonsRecherche = new JPanel(new BorderLayout());

        panneauHaut.add(new JLabel("Recherche : "), BorderLayout.WEST);
        panneauHaut.add(champRecherche, BorderLayout.CENTER);
        panneauBoutonsRecherche.add(boutonRechercher, BorderLayout.CENTER);
  
        panneauHaut.add(panneauBoutonsRecherche, BorderLayout.EAST);

        JPanel panneauBoutonsActions = new JPanel();
        panneauBoutonsActions.add(boutonAjouter);
        panneauBoutonsActions.add(boutonModifier);
        panneauBoutonsActions.add(boutonSupprimer);
        panneauBas.add(panneauBoutonsActions);

        panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);
        panneauPrincipal.add(new JScrollPane(tableClients), BorderLayout.CENTER);
        panneauPrincipal.add(panneauBas, BorderLayout.SOUTH);

        panneauOnglets.addTab("Clients", panneauPrincipal);

        boutonRechercher.addActionListener(e -> {
            String texteRecherche = champRecherche.getText().trim().toLowerCase(); 
            try {
               
                List<Client> resultats = clientDAO.chercherParNom(texteRecherche);
                tableClients.setModel(creerModeleTableClients(resultats));
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

     

        boutonAjouter.addActionListener(e -> ajouterClient());
        boutonModifier.addActionListener(e -> modifierClient());
        boutonSupprimer.addActionListener(e -> supprimerClient());
    }
    
    
     private void ajouterOngletMedicaments() throws SQLException {
         MedicamentDAO medicamentDAO = new MedicamentDAO();
         listeMedicaments = medicamentDAO.getAll();

         tableMedicaments = new JTable(creerModeleTableMedicaments(listeMedicaments));

         JTextField champRecherche = new JTextField();
         JButton boutonRechercher = new JButton("Rechercher");
   
         JButton boutonAjouter = new JButton("Ajouter");
         JButton boutonModifier = new JButton("Modifier");
         JButton boutonSupprimer = new JButton("Supprimer");

         JPanel panneauPrincipal = new JPanel(new BorderLayout());
         JPanel panneauHaut = new JPanel(new BorderLayout());
         JPanel panneauBas = new JPanel();
         JPanel panneauBoutonsRecherche = new JPanel(new BorderLayout());

         panneauHaut.add(new JLabel("Recherche : "), BorderLayout.WEST);
         panneauHaut.add(champRecherche, BorderLayout.CENTER);
         panneauBoutonsRecherche.add(boutonRechercher, BorderLayout.CENTER);
       
         panneauHaut.add(panneauBoutonsRecherche, BorderLayout.EAST);

         JPanel panneauBoutonsActions = new JPanel();
         panneauBoutonsActions.add(boutonAjouter);
         panneauBoutonsActions.add(boutonModifier);
         panneauBoutonsActions.add(boutonSupprimer);
         panneauBas.add(panneauBoutonsActions);

         panneauPrincipal.add(panneauHaut, BorderLayout.NORTH);
         panneauPrincipal.add(new JScrollPane(tableMedicaments), BorderLayout.CENTER);
         panneauPrincipal.add(panneauBas, BorderLayout.SOUTH);

         panneauOnglets.addTab("Médicaments", panneauPrincipal);

         boutonRechercher.addActionListener(e -> {
             String texteRecherche = champRecherche.getText().trim();

             try {
                 List<Medicament> resultats = medicamentDAO.chercherParNom(texteRecherche);
                 tableMedicaments.setModel(creerModeleTableMedicaments(resultats));
             } catch (SQLException ex) {
                 ex.printStackTrace();
                 JOptionPane.showMessageDialog(null, "Erreur lors de la recherche : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
             }
         });


       

         boutonAjouter.addActionListener(e -> ajouterMedicament());
         boutonModifier.addActionListener(e -> modifierMedicament());
         boutonSupprimer.addActionListener(e -> supprimerMedicament());
     }
     
     private void ajouterOngletProfil(String nomUtilisateur, String motDePasse) throws SQLException {
         Utilisateur utilisateur = new UtilisateurDAO().getAllInformations(nomUtilisateur, motDePasse);

         JPanel panneauProfil = new JPanel(new BorderLayout());
         panneauProfil.setBackground(Color.WHITE);

         JPanel contenuProfil = new JPanel();
         contenuProfil.setLayout(new BoxLayout(contenuProfil, BoxLayout.Y_AXIS));
         contenuProfil.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
         contenuProfil.setBackground(Color.WHITE);

         String[][] infos = {
             {"Nom :", utilisateur.getNom()},
             {"Prénom :", utilisateur.getPrenom()},
             {"Email :", utilisateur.getEmail()},
             {"Téléphone :", utilisateur.getTelephone()}
         };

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
             champ.setBorder(BorderFactory.createCompoundBorder(
                 BorderFactory.createLineBorder(new Color(220, 220, 220)),
                 BorderFactory.createEmptyBorder(5, 8, 5, 8)
             ));

             ligne.add(label, BorderLayout.WEST);
             ligne.add(champ, BorderLayout.CENTER);
             contenuProfil.add(ligne);
             contenuProfil.add(Box.createVerticalStrut(15)); // espace entre les champs
         }

         panneauProfil.add(contenuProfil, BorderLayout.CENTER);
         panneauOnglets.addTab("Coordonnées", panneauProfil);
     }
    
     
  
    private void ajouterClient() {
        JTextField champNom = new JTextField();
        JTextField champPrenom = new JTextField();
        JTextField champTelephone = new JTextField();
        JTextField champAdresse = new JTextField();
        JTextField champCredit = new JTextField();

        Object[] champs = {
            "Nom :", champNom,
            "Prénom :", champPrenom,
            "Téléphone :", champTelephone,
            "Adresse :", champAdresse,
            "Crédit :", champCredit
        };

        int choix = JOptionPane.showConfirmDialog(null, champs, "Ajouter un client", 
                JOptionPane.OK_CANCEL_OPTION);

        if (choix == JOptionPane.OK_OPTION) {
            try {
                String nom = champNom.getText().trim();
                String prenom = champPrenom.getText().trim();
                String telephone = champTelephone.getText().trim();
                String adresse = champAdresse.getText().trim();
                double credit = Double.parseDouble(champCredit.getText().trim());

                if (nom.isEmpty() || prenom.isEmpty() || telephone.isEmpty() || adresse.isEmpty()) {
                    JOptionPane.showMessageDialog(null, 
                        "Tous les champs doivent être remplis", 
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!telephone.matches("\\d{8,10}")) {
                    JOptionPane.showMessageDialog(null,
                        "Le numéro de téléphone doit contenir 8 à 10 chiffres",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (credit < 0) {
                    JOptionPane.showMessageDialog(null,
                        "Le crédit ne peut pas être négatif",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Client nouveauClient = new Client(0, nom, prenom, credit, adresse, telephone);
                ClientDAO clientDAO = new ClientDAO();
                clientDAO.ajouter(nouveauClient);

                listeClients = clientDAO.getAll();
                tableClients.setModel(creerModeleTableClients(listeClients));
                
                JOptionPane.showMessageDialog(null, 
                    "Client ajouté avec succès", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Veuillez entrer un montant valide pour le crédit",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erreur : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modifierClient() {
        int ligneSelectionnee = tableClients.getSelectedRow();
        
        if (ligneSelectionnee == -1) {
            JOptionPane.showMessageDialog(null,
                "Veuillez sélectionner un client à modifier",
                "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idClient = (int) tableClients.getValueAt(ligneSelectionnee, 0);
        String nom = (String) tableClients.getValueAt(ligneSelectionnee, 1);
        String prenom = (String) tableClients.getValueAt(ligneSelectionnee, 2);
        String telephone = (String) tableClients.getValueAt(ligneSelectionnee, 3);
        String adresse = (String) tableClients.getValueAt(ligneSelectionnee, 4);
        double credit = (double) tableClients.getValueAt(ligneSelectionnee, 5);

        JTextField champNom = new JTextField(nom);
        JTextField champPrenom = new JTextField(prenom);
        JTextField champTelephone = new JTextField(telephone);
        JTextField champAdresse = new JTextField(adresse);
        JTextField champCredit = new JTextField(String.valueOf(credit));

        Object[] champs = {
            "Nom :", champNom,
            "Prénom :", champPrenom,
            "Téléphone :", champTelephone,
            "Adresse :", champAdresse,
            "Crédit :", champCredit
        };

        int choix = JOptionPane.showConfirmDialog(null, champs, "Modifier le client",
                JOptionPane.OK_CANCEL_OPTION);

        if (choix == JOptionPane.OK_OPTION) {
            try {
                String nouveauNom = champNom.getText().trim();
                String nouveauPrenom = champPrenom.getText().trim();
                String nouveauTelephone = champTelephone.getText().trim();
                String nouvelleAdresse = champAdresse.getText().trim();
                double nouveauCredit = Double.parseDouble(champCredit.getText().trim());

                if (nouveauNom.isEmpty() || nouveauPrenom.isEmpty() || 
                    nouveauTelephone.isEmpty() || nouvelleAdresse.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Tous les champs doivent être remplis",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!nouveauTelephone.matches("\\d{8,10}")) {
                    JOptionPane.showMessageDialog(null,
                        "Le numéro de téléphone doit contenir 8 à 10 chiffres",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (nouveauCredit < 0) {
                    JOptionPane.showMessageDialog(null,
                        "Le crédit ne peut pas être négatif",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Client clientModifie = new Client(idClient, nouveauNom, nouveauPrenom, 
                                                 nouveauCredit, nouvelleAdresse, nouveauTelephone);
                ClientDAO clientDAO = new ClientDAO();
                clientDAO.modifier(clientModifie);

                listeClients = clientDAO.getAll();
                tableClients.setModel(creerModeleTableClients(listeClients));
                
                JOptionPane.showMessageDialog(null,
                    "Client modifié avec succès",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Veuillez entrer un montant valide pour le crédit",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erreur : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerClient() {
        int ligneSelectionnee = tableClients.getSelectedRow();
        
        if (ligneSelectionnee == -1) {
            JOptionPane.showMessageDialog(null,
                "Veuillez sélectionner un client à supprimer",
                "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idClient = (int) tableClients.getValueAt(ligneSelectionnee, 0);
        String nomClient = (String) tableClients.getValueAt(ligneSelectionnee, 1);
        String prenomClient = (String) tableClients.getValueAt(ligneSelectionnee, 2);

        int confirmation = JOptionPane.showConfirmDialog(null,
            "Etes-vous sûr de vouloir supprimer le client " + nomClient + " " + prenomClient + " ?",
            "Confirmation de suppression", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirmation == JOptionPane.YES_OPTION) {
            try {
                ClientDAO clientDAO = new ClientDAO();
                clientDAO.supprimer(idClient);

                listeClients = clientDAO.getAll();
                tableClients.setModel(creerModeleTableClients(listeClients));
                
                JOptionPane.showMessageDialog(null,
                    "Client supprimé avec succès",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null,
                    "Erreur lors de la suppression : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private TableModel creerModeleTableMedicaments(List<Medicament> medicaments) {
        String[] colonnes = {"ID", "Nom", "Description", "Prix", "Quantité"};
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
    
    private TableModel creerModeleTableClients(List<Client> clients) {
        String[] colonnes = {"ID", "Nom", "Prénom", "Téléphone", "Adresse", "Crédit"};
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

    
    private void ajouterMedicament() {
        JTextField champNom = new JTextField();
        JTextField champDescription = new JTextField();
        JTextField champPrix = new JTextField();
        JTextField champQuantite = new JTextField();

        Object[] champs = {
            "Nom :", champNom,
            "Description :", champDescription,
            "Prix :", champPrix,
            "Quantité :", champQuantite
        };

        int choix = JOptionPane.showConfirmDialog(null, champs, "Ajouter un médicament",
                JOptionPane.OK_CANCEL_OPTION);

        if (choix == JOptionPane.OK_OPTION) {
            try {
                String nom = champNom.getText().trim();
                String description = champDescription.getText().trim();
                double prix = Double.parseDouble(champPrix.getText().trim());
                int quantite = Integer.parseInt(champQuantite.getText().trim());

                if (nom.isEmpty() || description.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Tous les champs doivent être remplis",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (prix <= 0 || quantite <= 0) {
                    JOptionPane.showMessageDialog(null,
                        "Le prix et la quantité doivent être positifs",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Medicament nouveauMedicament = new Medicament(0, nom, description, prix, quantite);
                MedicamentDAO medicamentDAO = new MedicamentDAO();
                medicamentDAO.ajouter(nouveauMedicament);

                listeMedicaments = medicamentDAO.getAll();
                tableMedicaments.setModel(creerModeleTableMedicaments(listeMedicaments));
                
                JOptionPane.showMessageDialog(null,
                    "Médicament ajouté avec succès",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Veuillez entrer des valeurs numériques valides pour le prix et la quantité",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erreur : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void modifierMedicament() {
        int ligneSelectionnee = tableMedicaments.getSelectedRow();
        
        if (ligneSelectionnee == -1) {
            JOptionPane.showMessageDialog(null,
                "Veuillez sélectionner un médicament à modifier",
                "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idMedicament = (int) tableMedicaments.getValueAt(ligneSelectionnee, 0);
        String nom = (String) tableMedicaments.getValueAt(ligneSelectionnee, 1);
        String description = (String) tableMedicaments.getValueAt(ligneSelectionnee, 2);
        double prix = (double) tableMedicaments.getValueAt(ligneSelectionnee, 3);
        int quantite = (int) tableMedicaments.getValueAt(ligneSelectionnee, 4);

        JTextField champNom = new JTextField(nom);
        JTextField champDescription = new JTextField(description);
        JTextField champPrix = new JTextField(String.valueOf(prix));
        JTextField champQuantite = new JTextField(String.valueOf(quantite));

        Object[] champs = {
            "Nom :", champNom,
            "Description :", champDescription,
            "Prix :", champPrix,
            "Quantité :", champQuantite
        };

        int choix = JOptionPane.showConfirmDialog(null, champs, "Modifier le médicament",
                JOptionPane.OK_CANCEL_OPTION);

        if (choix == JOptionPane.OK_OPTION) {
            try {
                String nouveauNom = champNom.getText().trim();
                String nouvelleDescription = champDescription.getText().trim();
                double nouveauPrix = Double.parseDouble(champPrix.getText().trim());
                int nouvelleQuantite = Integer.parseInt(champQuantite.getText().trim());

                if (nouveauNom.isEmpty() || nouvelleDescription.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Tous les champs doivent être remplis",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (nouveauPrix <= 0 || nouvelleQuantite <= 0) {
                    JOptionPane.showMessageDialog(null,
                        "Le prix et la quantité doivent être positifs",
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Medicament medicamentModifie = new Medicament(idMedicament, nouveauNom, 
                                                            nouvelleDescription, nouveauPrix, nouvelleQuantite);
                MedicamentDAO medicamentDAO = new MedicamentDAO();
                medicamentDAO.modifier(medicamentModifie);

                listeMedicaments = medicamentDAO.getAll();
                tableMedicaments.setModel(creerModeleTableMedicaments(listeMedicaments));
                
                JOptionPane.showMessageDialog(null,
                    "Médicament modifié avec succès",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                    "Veuillez entrer des valeurs numériques valides pour le prix et la quantité",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                    "Erreur : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void supprimerMedicament() {
        int ligneSelectionnee = tableMedicaments.getSelectedRow();
        
        if (ligneSelectionnee == -1) {
            JOptionPane.showMessageDialog(null,
                "Veuillez sélectionner un médicament à supprimer",
                "Avertissement", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int idMedicament = (int) tableMedicaments.getValueAt(ligneSelectionnee, 0);
        String nomMedicament = (String) tableMedicaments.getValueAt(ligneSelectionnee, 1);

        int confirmation = JOptionPane.showConfirmDialog(null,
            "Êtes-vous sûr de vouloir supprimer le médicament " + nomMedicament + " ?",
            "Confirmation de suppression", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirmation == JOptionPane.YES_OPTION) {
            try {
                MedicamentDAO medicamentDAO = new MedicamentDAO();
                medicamentDAO.supprimer(idMedicament);

                listeMedicaments = medicamentDAO.getAll();
                tableMedicaments.setModel(creerModeleTableMedicaments(listeMedicaments));
                
                JOptionPane.showMessageDialog(null,
                    "Médicament supprimé avec succès",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null,
                    "Erreur lors de la suppression : " + e.getMessage(),
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    
}