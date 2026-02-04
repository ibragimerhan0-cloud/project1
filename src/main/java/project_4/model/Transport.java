package project_4.model;

import java.util.Objects;

public abstract class Transport {
    private int id;
    private String routeNumber;
    private int capacity;
    private String color;

    public Transport(int id, String routeNumber, int capacity, String color) {
        this.id = id;
        this.routeNumber = routeNumber;
        setCapacity(capacity);
        this.color = color;
    }

    public Transport(String routeNumber, int capacity, String color) {
        this(0, routeNumber, capacity, color);
    }

    public abstract String getType();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRouteNumber() { return routeNumber; }
    public void setRouteNumber(String routeNumber) { this.routeNumber = routeNumber; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) {
        if (capacity <= 0) { this.capacity = 1; return; }
        this.capacity = capacity;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    @Override
    public String toString() {
        return getType() + " {id=" + id + ", route=" + routeNumber + ", capacity=" + capacity + ", color=" + color + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transport)) return false;
        Transport t = (Transport) o;
        return id == t.id && capacity == t.capacity
                && Objects.equals(getType(), t.getType())
                && Objects.equals(routeNumber, t.routeNumber)
                && Objects.equals(color, t.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, getType(), routeNumber, capacity, color);
    }
}
