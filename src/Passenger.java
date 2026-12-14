public abstract class Passenger {

    protected final String name;
    protected final String id;
    protected Car reservedCar;
    protected double tripCost;

    public Passenger(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public Car getReservedCar() {
        return reservedCar;
    }

    public double getTripCost() {
        return tripCost;
    }

    public void setReservedCar(Car reservedCar) {
        this.reservedCar = reservedCar;
    }

    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }

    public void displayDetails() {
        System.out.println("Passenger Name: " + name);
        System.out.println("Passenger ID: " + id);
        if (reservedCar != null) {
            System.out.println("Car Code: " + reservedCar.getCode());
            System.out.println("Route Trip Price: " + reservedCar.getFixedRoute().getTripPrice());
            System.out.println("Trip Cost: " + tripCost);
        } else {
            System.out.println("No reserved car!");
        }
    }

    public abstract void reserveCar(Car car);
}
