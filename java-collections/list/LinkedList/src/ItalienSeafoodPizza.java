public class ItalienSeafoodPizza extends Pizza {
    public ItalienSeafoodPizza(){
        super("ItalienSeafoodPizza");
    }

    @Override
    public String prepare() {
       return "Préparer la pizza aux fruits de mer avec épices Italien";
    }

    @Override
    public String bake() {
        return "Cuire la pizza aux fruits de mer avec épices Italien";
    }

    @Override
    public String cut() {
       return "Couper la pizza aux fruits de mer avec épices Italien";
    }

    @Override
    public String box() {
        return "Emballer la pizza aux fruits de mer avec épices Italien";
    }

}
