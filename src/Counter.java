public class Counter {
    private static final Counter instance = new Counter();

    private Counter() {
    }

    public static Counter getInstance() {
        return instance;
    }
}
