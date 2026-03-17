public class Car {
    private String model;

        public Car(String model) {
            this.model = model;
        }
        public String getModel() {
           return model;
    }

    public static class Engine {
            private int horsepower;
            public Engine (int horsepower){
                this.horsepower = horsepower;
            }
    }

    public Engine spec (int horsepower) {
        return new Engine(horsepower);
    }

}
