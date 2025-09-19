public class Car {
    private final String brand;
    private final String color;
    private final int doors;
    private final boolean sunroof;
    private final boolean gps;

    // Private constructor to force use of Builder
    private Car(CarBuilder builder) {
        this.brand = builder.brand;
        this.color = builder.color;
        this.doors = builder.doors;
        this.sunroof = builder.sunroof;
        this.gps = builder.gps;
    }

    @Override
    public String toString() {
        return "Car [brand=" + brand + ", color=" + color + 
               ", doors=" + doors + ", sunroof=" + sunroof + ", gps=" + gps + "]";
    }

    // Static Inner Builder Class
    public static class CarBuilder {
        private String brand;
        private String color;
        private int doors;
        private boolean sunroof;
        private boolean gps;

        public CarBuilder brand(String brand) {
            this.brand = brand;
            return this;
        }
        public CarBuilder color(String color) {
            this.color = color;
            return this;
        }
        public CarBuilder doors(int doors) {
            this.doors = doors;
            return this;
        }
        public CarBuilder sunroof(boolean sunroof) {
            this.sunroof = sunroof;
            return this;
        }
        public CarBuilder gps(boolean gps) {
            this.gps = gps;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }
}
