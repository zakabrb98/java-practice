package exo2school;

import jdk.jshell.Snippet;

import java.util.LinkedList;

public class Client {
    private String nom , prenom , type ;
    private int numt ;
    private LinkedList<Commande> Listcommand = new LinkedList<>();

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getType() {
        return type;
    }

    public int getNumt() {
        return numt;
    }

    public LinkedList<Commande> getListcommand() {
        return Listcommand;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setNumt(int numt) {
        this.numt = numt;
    }

    public void setListcommand(LinkedList<Commande> listcommand) {
        Listcommand = listcommand;
    }

    public Client(String nom, String prenom, String type, int numt, LinkedList<Commande> listcommand) {
        this.nom = nom;
        this.prenom = prenom;
        this.type = type;
        this.numt = numt;
        Listcommand = listcommand;
    }
    public void Ajoutercommande(Commande c1){
        if (Listcommand.contains(c1)) throw new IllegalArgumentException("this commande is alearedy exist");
        else Listcommand.add(c1);
    }
    public void Modifiercommande(int id, Commande nouvelleCommande) {
        for (int i = 0; i < Listcommand.size(); i++) {
            if (Listcommand.get(i).getIdcmd() == id) {
                Listcommand.set(i, nouvelleCommande);
                System.out.println("ur operation done");
                return;
            }
        }
        System.out.println(" this commande doesn't exist ");
    }
    public void listcommandespayes() {
        for (Commande c : Listcommand) {
           if (c.isStatut()){
               System.out.println(c.AfficherDétails());
           }
        }
    }
    public void listecommandenonpayes(){
        for (Commande c : Listcommand){
            System.out.println(c.AfficherDétails());
        }
    }
}
