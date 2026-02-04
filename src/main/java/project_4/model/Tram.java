package project_4.model;

public class Tram extends Transport {
    public Tram(int id, String routeNumber, int capacity, String color) {
        super(id, routeNumber, capacity, color);
    }
    public Tram(String routeNumber, int capacity, String color) {
        super(routeNumber, capacity, color);
    }
    @Override
    public String getType() { return "Tram"; }
}

