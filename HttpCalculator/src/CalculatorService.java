public class CalculatorService {

    public int calculate(String operation, int a, int b) throws IllegalAccessException {
        return switch (operation) {
            case "add" -> a + b;
            case "subtract" -> a - b;
            case "multiply" -> a * b;
            case "divide" -> {
                if (b == 0) {
                    throw new IllegalAccessException("Division by zero!");
                }

                yield a / b;
            }
            default -> throw new IllegalAccessException("Unknown operation!");
        };
    }
}
