package modele;

public class Utilisateur {
private int id;
private String nom;
private String prenom;
private String role;
private String username;
private String email;
private String  telephone;
private String passowrd;

public Utilisateur(int id, String nom, String prenom, String role,String email,String telephone, String username, String password) {
	
	this.id = id;
	this.nom = nom;
	this.prenom = prenom;
	this.role = role;
	this.email=email;
	this.telephone=telephone;
	this.username = username;
	this.passowrd=password;
	
}


public String getEmail() {
	return email;
}

public String getTelephone() {
	return telephone;
}


public void setTelephone(String telephone) {
	this.telephone = telephone;
}


public void setEmail(String email) {
	this.email = email;
}


public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getNom() {
	return nom;
}
public void setNom(String nom) {
	this.nom = nom;
}
public String getPrenom() {
	return prenom;
}
public void setPrenom(String prenom) {
	this.prenom = prenom;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}


public String getPassowrd() {
	return passowrd;
}


public void setPassowrd(String passowrd) {
	this.passowrd = passowrd;
}








}
