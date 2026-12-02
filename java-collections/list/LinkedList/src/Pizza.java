public abstract class Pizza {
    public String type ;
    public Pizza(String type){
        this.type=type;
    }
    public abstract String prepare();
    public abstract String bake();
    public abstract String cut();
    public abstract String box();
}
