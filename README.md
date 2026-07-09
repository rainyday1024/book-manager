# 도서 관리 콘솔 프로그램

Java + Oracle(JDBC) 기반의 도서 CRUD 콘솔 프로그램입니다.
DAO 인터페이스로 저장소를 분리해 **DB 없이 인메모리 모드**로도 실행됩니다.

## 구조

```
book-manager/
├── src/
│   ├── Book.java           # 모델
│   ├── BookDao.java        # 저장소 인터페이스
│   ├── MemoryBookDao.java  # 인메모리 구현 (테스트용)
│   ├── OracleBookDao.java  # Oracle JDBC 구현
│   └── BookApp.java        # 콘솔 UI (main)
└── sql/
    └── book.sql            # 테이블/시퀀스 DDL + 샘플 데이터
```

## 실행 방법

### 1) 인메모리 모드 (DB 불필요)

```bash
javac src/*.java
java -cp src BookApp
```

### 2) Oracle 모드

1. `sql/book.sql` 실행 (테이블 + 시퀀스 생성)
2. `OracleBookDao.java`의 URL/USER/PASS를 환경에 맞게 수정
3. ojdbc 드라이버를 클래스패스에 추가해 실행

```bash
java -cp "src;ojdbc11.jar" BookApp --oracle    # Windows
java -cp "src:ojdbc11.jar" BookApp --oracle    # macOS/Linux
```

## 기능

- 도서 목록 / 등록 / 수정(부분 수정 지원) / 삭제
- 잘못된 숫자 입력 방어 (재입력 유도)
- PreparedStatement 사용으로 SQL Injection 방지
