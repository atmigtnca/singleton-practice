# singleton-practice

초급프로젝트 11주차 실습: Singleton 패턴 구현 및 단일 인스턴스 확인

## 언어와 실행 환경
- 언어: Java
- JDK: OpenJDK 21.0.13 (javac 21.0.13)

## 파일 구성
- `src/Counter.java` : Singleton 클래스 (카운터 상태 포함)
- `src/Main.java` : 동일 인스턴스 비교와 상태 공유를 확인하는 실행 코드

## 실행 방법
```
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## 실행 결과
```
[동일 인스턴스 확인]
a == b : true
a 해시코드 : 692404036
b 해시코드 : 692404036

[상태 공유 확인]
변경 전 b.getCount() : 0
a.increase() 3번 호출
변경 후 b.getCount() : 3
```
해시코드 값은 실행할 때마다 달라질 수 있지만 a와 b는 항상 같은 값이 나온다.

## 설명
인스턴스는 Counter 클래스 안의 `private static final` 필드 `instance`에 보관했고 클래스가 처음 로드될 때 한 번만 만들어진다.
생성자를 `private`으로 막아 두어서 클래스 밖에서는 `new Counter()`를 쓸 수 없고 인스턴스는 `getInstance()`로만 얻을 수 있다.
`getInstance()`는 새로 만들지 않고 이미 만들어 둔 `instance`를 그대로 돌려주므로 여러 번 호출해도 객체는 하나뿐이다.
`a == b`는 값이 아니라 참조를 비교하는데 결과가 true였다. 그러니 a와 b는 같은 객체를 가리킨다.
a로 카운트를 3번 올리고 b로 읽었더니 3이 나와서 두 변수가 하나의 인스턴스와 상태를 공유한다는 것도 확인했다.
