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
