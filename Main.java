

public class Main {
    public static void main(String[] args) {
        Car car = new Car.CarBuilder()
                        .brand("Toyota")
                        .color("Red")
                        .doors(4)
                        .sunroof(true)
                        .gps(true)
                        .build();

        System.out.println(car);
    }
}
