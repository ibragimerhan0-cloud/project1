package project_4.model;

public class Bus extends Transport {
    public Bus(int id, String routeNumber, int capacity, String color) {
        super(id, routeNumber, capacity, color);
    }
    public Bus(String routeNumber, int capacity, String color) {
        super(routeNumber, capacity, color);
    }
    @Override
    public String getType() { return "Bus"; }
}
