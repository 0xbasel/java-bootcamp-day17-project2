import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Route r1 = new Route("Ad Difa", "Al-masjid Al-nabawi", 50);
        Route r2 = new Route("Al-Arid", "Al-Narjis", 40);

        Car c1 = new Car("001", r1, 4);
        Car c2 = new Car("002", r2, 0);

        List<Passenger> passengers = new ArrayList<>();

        Passenger subscriberPassenger = new SubscriberPassenger("Basel", "111");
        passengers.add(subscriberPassenger);

        Passenger nonSubscriberPassenger = new NonSubscriberPassenger("Ahmed", "112", true);
        passengers.add(nonSubscriberPassenger);

        try {
            System.out.println("Reservation of c1:");
            subscriberPassenger.reserveCar(c1);

            System.out.println("Reservation of c2:");
            // will throw an error because the max capacity is zero
            nonSubscriberPassenger.reserveCar(c2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("===");
        subscriberPassenger.displayDetails();

        System.out.println("===");
        nonSubscriberPassenger.displayDetails();
    }
}