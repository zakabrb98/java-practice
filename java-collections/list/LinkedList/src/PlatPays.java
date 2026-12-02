import java.util.LinkedList;

public class PlatPays {

    private String pays;
    private LinkedList<Pizza> pizzas;

    // Constructeur
    public PlatPays(String pays) {
        this.pays = pays;
        this.pizzas = new LinkedList<>();
    }

    // Ajouter une pizza
    public void ajouterPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    // Afficher les pizzas
    public void afficherPizza() {

        System.out.println("Pays : " + pays);

        for (Pizza pizza : pizzas) {

            System.out.println(pizza.prepare());
            System.out.println(pizza.bake());
            System.out.println(pizza.cut());
            System.out.println(pizza.box());

        }
    }
}