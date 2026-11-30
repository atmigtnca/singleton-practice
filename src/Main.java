public class Main {
    public static void main(String[] args) {
        Counter a = Counter.getInstance();
        Counter b = Counter.getInstance();

        System.out.println("[동일 인스턴스 확인]");
        System.out.println("a == b : " + (a == b));
        System.out.println("a 해시코드 : " + System.identityHashCode(a));
        System.out.println("b 해시코드 : " + System.identityHashCode(b));
    }
}
