package vue;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.*;

import dao.UtilisateurDAO;

public class InterfaceLogin {
	JFormattedTextField inp1;
	JPasswordField inp2;
	JButton btn;

	public InterfaceLogin() {
		JFrame f = new JFrame("Interface Login");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JLayeredPane panneau = new JLayeredPane();
		panneau.setLayout(new BorderLayout());

		JPanel formPanel = new JPanel();
		formPanel.setLayout(new GridLayout(4, 1, 5, 5)); 
		formPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
		formPanel.setBackground(new Color(245, 248, 255));

		JLabel label1 = new JLabel("Nom d'utilisateur :");
		label1.setFont(new Font("Arial", Font.BOLD, 18));

		JLabel label2 = new JLabel("Mot de passe :");
		label2.setFont(new Font("Arial", Font.BOLD, 18));

		inp1 = new JFormattedTextField();
		inp1.setPreferredSize(new Dimension(280, 35));
		inp1.setFont(new Font("Arial", Font.BOLD, 20));

		inp2 = new JPasswordField();
		inp2.setPreferredSize(new Dimension(280, 35));
		inp2.setFont(new Font("Arial", Font.BOLD, 20));

		btn = new JButton("Connexion");
		btn.setPreferredSize(new Dimension(150, 35));
		btn.setBackground(new Color(70, 130, 180));
		btn.setForeground(Color.WHITE);
		btn.setFocusPainted(false);
		btn.setFont(new Font("Arial", Font.BOLD, 15));



		
		btn.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				String username = inp1.getText();
				char[] password = inp2.getPassword();
				String motDePasse = new String(password);
			
				UtilisateurDAO u = new UtilisateurDAO();

				try {
					if (u.verifierMotDePasse(username, motDePasse)) {
						String role = u.verifierRole(username);
						if ("pharmacien".equalsIgnoreCase(role)) {
							new InterfacePharmacien(username, motDePasse);
							f.dispose();

						} else if ("admin".equalsIgnoreCase(role)) {
							new InterfaceAdmin(username, motDePasse);
							f.dispose();

						} else {
							JOptionPane.showMessageDialog(f, "Role inconnu : " + role, "Erreur",
									JOptionPane.ERROR_MESSAGE);
						}
					} else {
						JOptionPane.showMessageDialog(f, "Nom d'utilisateur ou mot de passe incorrect", "Erreur",
								JOptionPane.ERROR_MESSAGE);
					}
				} catch (SQLException ex) {
					JOptionPane.showMessageDialog(f, "Erreur de connexion à la base de données : " + ex.getMessage(),
							"Erreur", JOptionPane.ERROR_MESSAGE);
					ex.printStackTrace();
				}
			}
		});

		formPanel.add(label1);
		formPanel.add(inp1);
		formPanel.add(label2);
		formPanel.add(inp2);

		JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 20));


		btnPanel.add(btn);

		panneau.add(formPanel, BorderLayout.CENTER);
		panneau.add(btnPanel, BorderLayout.PAGE_END);

		f.add(panneau);
		f.pack();
		f.setLocationRelativeTo(null);
		f.setVisible(true);
	}
}
