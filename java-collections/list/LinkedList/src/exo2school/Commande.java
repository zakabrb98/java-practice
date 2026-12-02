package exo2school;

import java.util.Date;

public class Commande {

    private int idcmd ;

    private Date datcmd ;

    private double Montant ;

    private double  MontantNP;

    private boolean Statut ;

    public int getIdcmd() {
        return idcmd;
    }

    public Date getDatcmd() {
        return datcmd;
    }

    public double getMontant() {
        return Montant;
    }

    public double getMontantNP() {
        return MontantNP;
    }

    public boolean isStatut() {
        return Statut;
    }

    public void setIdcmd(int idcmd) {
        this.idcmd = idcmd;
    }

    public void setDatcmd(Date datcmd) {
        this.datcmd = datcmd;
    }

    public void setMontant(double montant) {
        Montant = montant;
    }

    public void setMontantNP(double montantNP) {
        MontantNP = montantNP;
    }

    public void setStatut(boolean statut) {
        Statut = statut;
    }

    public Commande(int idcmd, Date datcmd, double montant , double montantNP) {
        this.idcmd = idcmd;
        this.datcmd = datcmd;
        if (montant<0)throw new IllegalArgumentException("le montant est <0");
        else this.Montant=montant;
        this.MontantNP=montantNP;
        this.Statut = (montant - montantNP == 0);
    }
    public String payer(){
      return   Statut==true ? "payer " : " non payer";
    }
    public String AfficherDétails(){
        return " id de command : " + idcmd+
                "| date de command : "+datcmd +
                "| montant : "+Montant+
                "| montant non payer : "+MontantNP+
                "| status : "+payer();
    }
}
