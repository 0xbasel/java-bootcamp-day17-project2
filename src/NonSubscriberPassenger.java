public class NonSubscriberPassenger extends Passenger {

    private boolean hasDiscountCoupon;

    public NonSubscriberPassenger(String name, String id, boolean hasDiscountCoupon) {
        super(name, id);
        this.hasDiscountCoupon = hasDiscountCoupon;
    }

    public boolean isHasDiscountCoupon() {
        return hasDiscountCoupon;
    }

    public void setHasDiscountCoupon(boolean hasDiscountCoupon) {
        this.hasDiscountCoupon = hasDiscountCoupon;
    }

    @Override
    public void reserveCar(Car car) {
        if (car.getMaxCapacity() <= 0) {
            throw new IllegalArgumentException("Car max capacity should be greater than 0");
        }
        double tripPrice = car.getFixedRoute().getTripPrice();
        if (hasDiscountCoupon) {
            tripCost = tripPrice - (tripPrice * 0.1);    // 10% off
            System.out.println("You have reserved car " + car.getCode() + " with 10% discount on trip cost!");
        } else {
            tripCost = tripPrice;
            System.out.println("You have reserved car " + car.getCode());
        }
        reservedCar = car;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Discount coupon: " + hasDiscountCoupon);
    }
}
