public class SubscriberPassenger extends Passenger {

    public SubscriberPassenger(String name, String id) {
        super(name, id);
    }

    @Override
    public void reserveCar(Car car) {
        if (car.getMaxCapacity() <= 0) {
            throw new IllegalArgumentException("Car max capacity should be greater than 0");
        }
        double tripPrice = car.getFixedRoute().getTripPrice();
        tripCost = tripPrice - (tripPrice * 0.5);   // 50% off
        reservedCar = car;
        System.out.println("You have reserved car " + car.getCode() + " with 50% discount on trip cost!");
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Discount: 50%");
    }
}
