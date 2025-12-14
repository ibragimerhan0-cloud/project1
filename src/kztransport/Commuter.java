package kztransport;

public class Commuter {
    private String name;
    private double balance;


    public Commuter(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }


    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    public void addMoney(double amount) {
        this.balance += amount;
        System.out.println(name + " пополнил карту на " + amount + ". Текущий баланс: " + this.balance);
    }
}