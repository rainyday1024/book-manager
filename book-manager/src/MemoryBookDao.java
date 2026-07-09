import java.util.ArrayList;
import java.util.List;

/** DB 없이 동작하는 인메모리 구현 (로컬 테스트용) */
public class MemoryBookDao implements BookDao {
    private final List<Book> books = new ArrayList<>();
    private int seq = 0;

    public MemoryBookDao() {
        insert("자바의 정석", "남궁성", 30000);
        insert("이펙티브 자바", "조슈아 블로크", 36000);
    }

    @Override
    public int insert(String title, String author, int price) {
        Book book = new Book(++seq, title, author, price);
        books.add(book);
        return book.getId();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public Book findById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    @Override
    public boolean update(Book book) {
        return findById(book.getId()) != null; // 참조 공유라 필드 수정만으로 반영됨
    }

    @Override
    public boolean delete(int id) {
        return books.removeIf(b -> b.getId() == id);
    }
}
