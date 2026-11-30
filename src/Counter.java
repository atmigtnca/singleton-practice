public class Counter {
    private static final Counter instance = new Counter();

    private int count = 0;

    private Counter() {
    }

    public static Counter getInstance() {
        return instance;
    }

    public void increase() {
        count++;
    }

    public int getCount() {
        return count;
    }
}
