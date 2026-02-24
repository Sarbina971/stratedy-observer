// ===== Strategy Pattern =====

// Интерфейс стратегии
interface PaymentStrategy {
    void pay(double amount);
}

// Реализации стратегий
class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount) {
        System.out.println("Оплата " + amount + " через карту: " + cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    public void pay(double amount) {
        System.out.println("Оплата " + amount + " через PayPal: " + email);
    }
}

class CryptoPayment implements PaymentStrategy {
    private String wallet;

    public CryptoPayment(String wallet) {
        this.wallet = wallet;
    }

    public void pay(double amount) {
        System.out.println("Оплата " + amount + " криптовалютой: " + wallet);
    }
}

// Контекст
class PaymentContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("Стратегия не выбрана!");
            return;
        }
        strategy.pay(amount);
    }
}


// ===== Observer Pattern =====

import java.util.*;

// Observer
interface Observer {
    void update(String currency, double rate);
}

// Subject
interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(String currency, double rate);
}

// Конкретный субъект
class CurrencyExchange implements Subject {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    public void notifyObservers(String currency, double rate) {
        for (Observer o : observers) {
            o.update(currency, rate);
        }
    }

    public void setRate(String currency, double rate) {
        System.out.println("\nКурс обновился: " + currency + " = " + rate);
        notifyObservers(currency, rate);
    }
}

// Наблюдатели
class BankObserver implements Observer {
    public void update(String currency, double rate) {
        System.out.println("Банк получил курс " + currency + ": " + rate);
    }
}

class InvestorObserver implements Observer {
    public void update(String currency, double rate) {
        System.out.println("Инвестор следит за " + currency + ": " + rate);
    }
}

class MobileAppObserver implements Observer {
    public void update(String currency, double rate) {
        System.out.println("Приложение обновило " + currency + ": " + rate);
    }
}


// ===== MAIN =====

public class Main {
    public static void main(String[] args) {

        // ===== Strategy DEMO =====
        System.out.println("=== Strategy Pattern ===");

        PaymentContext context = new PaymentContext();

        context.setStrategy(new CreditCardPayment("1111-2222"));
        context.executePayment(100);

        context.setStrategy(new PayPalPayment("user@mail.com"));
        context.executePayment(200);

        context.setStrategy(new CryptoPayment("0xABC"));
        context.executePayment(300);


        // ===== Observer DEMO =====
        System.out.println("\n=== Observer Pattern ===");

        CurrencyExchange exchange = new CurrencyExchange();

        Observer bank = new BankObserver();
        Observer investor = new InvestorObserver();
        Observer app = new MobileAppObserver();

        exchange.addObserver(bank);
        exchange.addObserver(investor);
        exchange.addObserver(app);

        exchange.setRate("USD", 500);
        exchange.setRate("EUR", 540);

        exchange.removeObserver(investor);

        exchange.setRate("BTC", 30000000);
    }
}