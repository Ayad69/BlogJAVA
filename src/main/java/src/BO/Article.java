package src.BO;

import java.util.Date;

public class Article {
    private String titre;
    private String contenu;
    private Date date;
    private User ecrivain;

    public Article(String titre, String contenu, Date date, User ecrivain) {
        this.titre = titre;
        this.contenu = contenu;
        this.date = date;
        this.ecrivain = ecrivain;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public String getContenu() {
        return contenu;
    }
    public void setContenu(String contenu) {
        this.contenu = contenu;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public User getEcrivain() {
        return ecrivain;
    }
    public void setEcrivain(User ecrivain) {
        this.ecrivain = ecrivain;
    }

    public String toString(){
        return "\nTitre : "+this.titre+"\nContenu : "+this.contenu+"\nDate : "+this.date+"\n";
    }

}
