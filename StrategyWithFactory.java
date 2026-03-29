import java.util.HashMap;
import java.util.Map;

// =======================
// 1. Strategy Interface
// =======================
interface PricingStrategy {
    double calculateFare(double distance);
}

// =======================
// 2. Concrete Strategies
// =======================
class NormalPricing implements PricingStrategy {
    public double calculateFare(double distance) {
        return distance * 10;
    }
}

class SurgePricing implements PricingStrategy {
    public double calculateFare(double distance) {
        return distance * 10 * 1.5;
    }
}

class DiscountPricing implements PricingStrategy {
    public double calculateFare(double distance) {
        return distance * 10 * 0.8;
    }
}

// =======================
// 3. Factory (Map-based)
// =======================
class PricingStrategyFactory {

    private static final Map<String, PricingStrategy> strategyMap = new HashMap<>();

    static {
        // Register all strategies in one place
        strategyMap.put("NORMAL", new NormalPricing());
        strategyMap.put("SURGE", new SurgePricing());
        strategyMap.put("DISCOUNT", new DiscountPricing());
    }

    public static PricingStrategy getStrategy(String type) {
        return strategyMap.getOrDefault(type, strategyMap.get("NORMAL"));
    }
}

// =======================
// 4. Service (clean now)
// =======================
class FareCalculator {

    public double calculateFare(String pricingType, double distance) {

        PricingStrategy strategy =
                PricingStrategyFactory.getStrategy(pricingType);

        return strategy.calculateFare(distance);
    }
}

// =======================
// 5. Main
// =======================
public class Main {
    public static void main(String[] args) {

        FareCalculator calculator = new FareCalculator();

        double normalFare = calculator.calculateFare("NORMAL", 10);
        System.out.println("Normal Fare: " + normalFare);

        double surgeFare = calculator.calculateFare("SURGE", 10);
        System.out.println("Surge Fare: " + surgeFare);

        double discountFare = calculator.calculateFare("DISCOUNT", 10);
        System.out.println("Discount Fare: " + discountFare);
    }
}
