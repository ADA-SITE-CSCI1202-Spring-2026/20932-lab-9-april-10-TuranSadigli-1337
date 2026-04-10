public class GenericPair<K, V> {
    private K key;
    private V value;

    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void setKey(K key) {
        this.key = key;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public void set(K key, V value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public String toString() {
        return "Pair{" + key + "=" + value + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        GenericPair<?, ?> pair = (GenericPair<?, ?>) obj;

        if (key != null ? !key.equals(pair.key) : pair.key != null) return false;
        return value != null ? value.equals(pair.value) : pair.value == null;
    }

    @Override
    public int hashCode() {
        int result = key != null ? key.hashCode() : 0;
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== Testing Generic Pair Class: ===\n");

        GenericPair<String, Integer> pair1 = new GenericPair<>("Age", 19);
        System.out.println("Pair 1: " + pair1);
        System.out.println("Key: " + pair1.getKey());
        System.out.println("Value: " + pair1.getValue());

        System.out.println();

        GenericPair<Integer, String> pair2 = new GenericPair<>(1, "One");
        System.out.println("Pair 2: " + pair2);

        pair2.setValue("Single");
        System.out.println("After update: " + pair2);

        System.out.println();

        GenericPair<Double, Boolean> pair3 = new GenericPair<>(10.12, true);
        System.out.println("Pair 3: " + pair3);

        pair3.set(2.71828, false);
        System.out.println("After set: " + pair3);

        System.out.println();

        GenericPair<String, Integer> pair4 = new GenericPair<>("Age", 19);
        GenericPair<String, Integer> pair5 = new GenericPair<>("Age", 19);
        GenericPair<String, Integer> pair6 = new GenericPair<>("Height", 180);

        System.out.println("pair1 equals pair4: " + pair1.equals(pair4));
        System.out.println("pair1 equals pair5: " + pair1.equals(pair5));
        System.out.println("pair1 equals pair6: " + pair1.equals(pair6));

        System.out.println();

        GenericPair<String, Integer> properPair = new GenericPair<>("Key", 120);
        System.out.println("Type-safe pair: " + properPair);
    }
}