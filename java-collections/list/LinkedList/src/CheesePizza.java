public class CheesePizza extends Pizza {
    public CheesePizza(){
        super("cheese pizza");
    }
    @Override
    public  String prepare(){
      return "Préparer la pizza au fromage";
    }
    @Override
    public String bake(){
      return "Cuire la pizza au fromage";
    }
    @Override
    public String cut(){
      return "Couper la pizza au fromage";
    }
    @Override
    public  String box(){
      return "Emballer la pizza au fromage";
    }
}
