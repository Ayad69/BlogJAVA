package src.BO;

import java.util.ArrayList;
import java.util.Date;

public class User {
    public int idUser;
    private String nom;
    private String prenom;
    private String dateNaiss;
    private String email;
    private String password;
    private boolean admin = false;
    private ArrayList<Article> mesArticles;
    
    public User(String nom, String prenom, String dateNaiss) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaiss = dateNaiss;
    }
    public int  getIdUser() {
        return idUser;
    }
    public void setIdUser(int idUser) {
        this.idUser = idUser;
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
    public String getDateNaiss() {
        return dateNaiss;
    }
    public void setDateNaiss(String dateNaiss) {
        this.dateNaiss = dateNaiss;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public boolean isAdmin() {
        return admin;
    }
    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public ArrayList<Article> getMesaArticles() {
        return mesArticles;
    }
    public void setMesaArticles(ArrayList<Article> mesaArticles) {
        this.mesArticles = mesaArticles;
    }

    
    public String toString(){
        return "Nom : "+this.nom+"\nPrenom : "+this.prenom+"\nAdmin : "+this.admin;
    }
}
