public class GenericNumeric<T extends Number> {
    private T value;

    public GenericNumeric(T value) {
        this.value = value;
    }

    public double getReciprocal() {
        return 1.0 / value.doubleValue();
    }

    public double getFractionalPart() {
        double doubleValue = value.doubleValue();
        return doubleValue - Math.floor(doubleValue);
    }

    public static boolean areAbsoluteValuesEqual(Number num1, Number num2) {
        return Math.abs(num1.doubleValue()) == Math.abs(num2.doubleValue());
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public static void main(String[] args) {
        System.out.println("=== Testing Generic Numeric Class ===\n");

        GenericNumeric<Integer> intNum = new GenericNumeric<>(5);
        System.out.println("Integer value: " + intNum.getValue());
        System.out.printf("Reciprocal: %g\n", intNum.getReciprocal());
        System.out.printf("Fractional part: %g\n\n", intNum.getFractionalPart());

        GenericNumeric<Double> doubleNum = new GenericNumeric<>(9.76);
        System.out.println("Double value: " + doubleNum.getValue());
        System.out.printf("Reciprocal: %g\n", doubleNum.getReciprocal());
        System.out.printf("Fractional part: %g\n\n", doubleNum.getFractionalPart());

        GenericNumeric<Float> floatNum = new GenericNumeric<>(3.14f);
        System.out.println("Float value: " + floatNum.getValue());
        System.out.printf("Reciprocal: %g\n", floatNum.getReciprocal());
        System.out.printf("Fractional part: %g\n\n", floatNum.getFractionalPart());

        System.out.println("=== Testing Absolute Value Equality ===");
        Double d1 = -5.0;
        Float f1 = 5.0f;
        Double d2 = -3.0;
        Float f2 = 4.0f;

        System.out.printf("abs(%g) vs abs(%g): %b\n", d1, f1,
                GenericNumeric.areAbsoluteValuesEqual(d1, f1));
        System.out.printf("abs(%g) vs abs(%g): %b\n", d2, f2,
                GenericNumeric.areAbsoluteValuesEqual(d2, f2));
    }
}