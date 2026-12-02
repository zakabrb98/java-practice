import exo2school.Client;
import exo2school.Commande;

void main() {
    LinkedList <Commande> commandes = new LinkedList<>();
    Commande c1 = new Commande(1111 , new Date(),131.99 , 31.99);
    Commande c2 = new Commande(1112 , new Date(),100.99 , 10.99);
    Commande c3 = new Commande(1113 , new Date(),200.99 , 200.99);
    System.out.println(c1.payer());
    System.out.println(c2.payer());
    System.out.println(c3.payer());
    System.out.println(c1.AfficherDétails());
    System.out.println(c2.AfficherDétails());
    System.out.println(c3.AfficherDétails());
    commandes.add(c1);
    commandes.add(c2);
    commandes.add(c3);
    Client client1 = new Client(
            "zaka",
            "bouchareb",
            "hoodie",
            06060606,
            commandes
    );






}