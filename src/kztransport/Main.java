package kztransport;

public class Main {
    public static void main(String[] args) {
        TransportService service = new TransportService("Astana", 90.0);

        Bus bus1 = new Bus("10", 50, "Зеленый");
        Bus bus2 = new Bus("32", 40, "Синий");
        Bus bus3 = new Bus("10", 60, "Красный"); // Еще один автобус 10 маршрута

        Commuter student = new Commuter("Алихан", 500.0);

        service.welcomeMessage();
        System.out.println("--- Список автобусов ---");
        bus1.printInfo();
        bus2.printInfo();
        bus3.printInfo();

        System.out.println("--- Действия пассажира ---");
        System.out.println("Пассажир: " + student.getName() + ", Баланс: " + student.getBalance());
        student.addMoney(200);

        System.out.println("--- Сравнение автобусов ---");

        if (bus1.getRouteNumber().equals(bus2.getRouteNumber())) {
            System.out.println("Автобус 1 и Автобус 2 идут по одному маршруту.");
        } else {
            System.out.println("Автобус 1 и Автобус 2 идут по РАЗНЫМ маршрутам.");
        }


        if (bus1.getRouteNumber().equals(bus3.getRouteNumber())) {
            System.out.println("Автобус 1 и Автобус 3 идут по ОДНОМУ маршруту.");
        } else {
            System.out.println("Автобус 1 и Автобус 3 идут по РАЗНЫМ маршрутам.");
        }
    }
}
