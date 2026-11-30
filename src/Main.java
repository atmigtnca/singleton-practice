public class Main {
    public static void main(String[] args) {
        Counter a = Counter.getInstance();
        Counter b = Counter.getInstance();

        System.out.println("[동일 인스턴스 확인]");
        System.out.println("a == b : " + (a == b));
        System.out.println("a 해시코드 : " + System.identityHashCode(a));
        System.out.println("b 해시코드 : " + System.identityHashCode(b));

        System.out.println();
        System.out.println("[상태 공유 확인]");
        System.out.println("변경 전 b.getCount() : " + b.getCount());
        a.increase();
        a.increase();
        a.increase();
        System.out.println("a.increase() 3번 호출");
        System.out.println("변경 후 b.getCount() : " + b.getCount());
    }
}
