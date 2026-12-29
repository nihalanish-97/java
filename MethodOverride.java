class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

public class MethodOverride extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with a button");
    }

    public static void main(String[] args) {
        MethodOverride b = new MethodOverride();
        b.start();
    }
}
