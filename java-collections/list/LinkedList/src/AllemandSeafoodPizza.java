import java.lang.ref.SoftReference;

public class AllemandSeafoodPizza extends Pizza {
      public AllemandSeafoodPizza(){
          super("AllemandSeafoodPizza");
      }
        @Override
        public String prepare() {
            return "Préparer la pizza aux fruits de mer avec épices Allemand";
        }

        @Override
        public String bake() {
            return  "Cuire la pizza aux fruits de mer avec épices Allemand";
        }

        @Override
        public String cut() {
            return "Couper la pizza aux fruits de mer avec épices Allemand";
        }

        @Override
        public String box() {
           return "Emballer la pizza aux fruits de mer avec épices Allemand";
        }
    }

