public class Car {

    private final String code;
    private final Route fixedRoute;
    private int maxCapacity;

    public Car(String code, Route fixedRoute, int maxCapacity) {
        this.code = code;
        this.fixedRoute = fixedRoute;
        this.maxCapacity = maxCapacity;
    }

    public String getCode() {
        return code;
    }

    public Route getFixedRoute() {
        return fixedRoute;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
}
