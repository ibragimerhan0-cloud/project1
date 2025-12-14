package kztransport;

public class TransportService {
    private String cityName;
    private double ticketPrice;

    public TransportService(String cityName, double ticketPrice) {
        this.cityName = cityName;
        this.ticketPrice = ticketPrice;
    }

    public String getCityName() {
        return cityName;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void welcomeMessage() {
        System.out.println("Добро пожаловать в транспортную систему города " + cityName + "!");
        System.out.println("Стоимость проезда: " + ticketPrice);
    }
}
