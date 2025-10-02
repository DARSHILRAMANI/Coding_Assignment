interface Vehicle {
    void drive();
}

class Car implements Vehicle {
    public void drive() {
        System.out.println("Driving a car... Vroom Vroom!");
    }
}

class Bike implements Vehicle {
    public void drive() {
        System.out.println("Riding a bike... Ring Ring!");
    }
}

class Truck implements Vehicle {
    public void drive() {
        System.out.println("Driving a truck... Honk Honk!");
    }
}

class VehicleFactory {
    public Vehicle createVehicle(String type) {
        switch (type.toLowerCase()) {
            case "car":
                return new Car();
            case "bike":
                return new Bike();
            case "truck":
                return new Truck();
            default:
                throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}

public class TransportApp {
    public static void main(String[] args) {
        VehicleFactory factory = new VehicleFactory();

        System.out.println("Creating and driving a car:");
        Vehicle car = factory.createVehicle("car");
        car.drive();

        System.out.println("Creating and riding a bike:");
        Vehicle bike = factory.createVehicle("bike");
        bike.drive();

        System.out.println("Creating and driving a truck:");
        Vehicle truck = factory.createVehicle("truck");
        truck.drive();
    }
}