package src;

import src.BO.Article;
import src.BO.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Article> articles = new ArrayList<Article>();
        Date d = new Date();
    System.out.println("Bienvenue dans le programme BlogJAVA");
    System.out.println("Voulez vous ecrire un blog (y/n)\n");
    Scanner sc = new Scanner(System.in);
    String choix = sc.next();
    if(choix.equals("y") || choix.equals("yes") || choix.equals("Y")){
        System.out.println("Votre nom : ");
        String nom = sc.next();
        System.out.println("Votre prenom : ");
        String prenom = sc.next();
        System.out.println("Votre dateNaiss : ");
        String date = sc.next();
        User u  = new User(nom,prenom,date);
        System.out.println("Coucou"+u.getPrenom());

        boolean fin = true;
        while(fin){
            System.out.println("====Ecrire un article====");
            System.out.println("Titre");
            String titre = sc.next();
            sc.nextLine();
            System.out.println("Contenu");
            String contenu = sc.next();

            Article a = new Article(titre,contenu,d,u);
            articles.add(a);

            System.out.println("Voulez vous re-ecrire un article (y/n) ?");
            sc.nextLine();
            String choix2  = sc.next();
            int i = 0;
            if(choix2.equals("n") ||  choix2.equals("N") || choix2.equals("no")){
                for(Article article : articles){
                    i++;
                    System.out.println("Article "+i);
                    System.out.println(article);
                }
                fin = false;
            }
            System.out.println("Aurevoir "+u.getNom()+" "+u.getPrenom()+" !");
        }

    }else {
        System.out.println("Aurevoir ! ");
    }

    }
}