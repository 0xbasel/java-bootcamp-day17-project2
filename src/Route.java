public class Route {

    private String pickup;
    private String destination;
    private double tripPrice;

    public Route(String pickup, String destination, double tripPrice) {
        this.pickup = pickup;
        this.destination = destination;
        this.tripPrice = tripPrice;
    }

    public String getPickup() {
        return pickup;
    }

    public String getDestination() {
        return destination;
    }

    public double getTripPrice() {
        return tripPrice;
    }

    public void setPickup(String pickup) {
        this.pickup = pickup;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTripPrice(double tripPrice) {
        this.tripPrice = tripPrice;
    }
}
