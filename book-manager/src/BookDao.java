import java.util.List;

/** 도서 저장소 인터페이스 — Oracle 구현과 메모리 구현을 교체 가능하게 분리 */
public interface BookDao {
    int insert(String title, String author, int price);
    List<Book> findAll();
    Book findById(int id);
    boolean update(Book book);
    boolean delete(int id);
}
