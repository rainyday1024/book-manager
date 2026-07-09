-- 도서 관리 프로그램용 Oracle 스키마
CREATE TABLE book (
    id     NUMBER        PRIMARY KEY,
    title  VARCHAR2(100) NOT NULL,
    author VARCHAR2(50),
    price  NUMBER(8)     DEFAULT 0
);

CREATE SEQUENCE book_seq START WITH 1 INCREMENT BY 1;

-- 샘플 데이터
INSERT INTO book VALUES (book_seq.NEXTVAL, '자바의 정석', '남궁성', 30000);
INSERT INTO book VALUES (book_seq.NEXTVAL, '이펙티브 자바', '조슈아 블로크', 36000);
COMMIT;
