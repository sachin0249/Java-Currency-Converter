interface CurrencyConverter {
    double DOLLAR_RATE = 83.0;
    double EURO_RATE = 90.0;
    double YEN_RATE = 0.55;

    void dollarToINR(double amount);
    void euroToINR(double amount);
    void yenToINR(double amount);
}

class Converter implements CurrencyConverter {

    public void dollarToINR(double amount) {
        System.out.println(amount + " USD = " + (amount * DOLLAR_RATE) + " INR");
    }

    public void euroToINR(double amount) {
        System.out.println(amount + " EURO = " + (amount * EURO_RATE) + " INR");
    }

    public void yenToINR(double amount) {
        System.out.println(amount + " YEN = " + (amount * YEN_RATE) + " INR");
    }
}

public class Main {
    public static void main(String[] args) {

        Converter c = new Converter();

        c.dollarToINR(10);
        c.euroToINR(5);
        c.yenToINR(100);
    }
}
