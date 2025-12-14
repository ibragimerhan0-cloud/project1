package kztransport;

public class Bus {
    private String routeNumber;
    private int capacity;
    private String color;

    public Bus(String routeNumber, int capacity, String color) {
        this.routeNumber = routeNumber;
        this.capacity = capacity;
        this.color = color;
    }
    public String getRouteNumber() {
        return routeNumber;
    }

    public void setRouteNumber(String routeNumber) {
        this.routeNumber = routeNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public String getColor() {
        return color;
    }
    public void printInfo() {
        System.out.println("Автобус маршрута: " + routeNumber + ", цвет: " + color + ", вместимость: " + capacity);
    }
}