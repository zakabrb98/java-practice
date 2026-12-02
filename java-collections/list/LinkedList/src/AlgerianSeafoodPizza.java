
    public class AlgerianSeafoodPizza extends Pizza {
        public AlgerianSeafoodPizza(){
            super("AlgerianSeafoodPizza ");
        }
        @Override
        public String prepare() {
           return "Préparer la pizza aux fruits de mer avec épices Algériens";
        }

        @Override
        public String bake() {
            return "Cuire la pizza aux fruits de mer avec épices Algériens";
        }

        @Override
        public String cut() {
            return "Couper la pizza aux fruits de mer avec épices Algériens";
        }

        @Override
        public String box() {
            return "Emballer la pizza aux fruits de mer avec épices Algériens";
        }
    }
