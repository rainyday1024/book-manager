import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Oracle JDBC 구현.
 * 실행 전 sql/book.sql 로 테이블을 만들고, ojdbc 드라이버를 클래스패스에 추가하세요.
 *   javac src/*.java
 *   java -cp "src;ojdbc11.jar" BookApp --oracle
 */
public class OracleBookDao implements BookDao {
    private static final String URL  = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER = "scott";
    private static final String PASS = "tiger";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    @Override
    public int insert(String title, String author, int price) {
        String sql = "INSERT INTO book (id, title, author, price) VALUES (book_seq.NEXTVAL, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, new String[] {"id"})) {
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setInt(3, price);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                return rs.next() ? rs.getInt(1) : -1;
            }
        } catch (SQLException e) {
            throw new RuntimeException("도서 등록 실패", e);
        }
    }

    @Override
    public List<Book> findAll() {
        String sql = "SELECT id, title, author, price FROM book ORDER BY id";
        List<Book> books = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                books.add(mapRow(rs));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException("도서 목록 조회 실패", e);
        }
    }

    @Override
    public Book findById(int id) {
        String sql = "SELECT id, title, author, price FROM book WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("도서 조회 실패", e);
        }
    }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE book SET title = ?, author = ?, price = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getPrice());
            ps.setInt(4, book.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("도서 수정 실패", e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM book WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("도서 삭제 실패", e);
        }
    }

    private Book mapRow(ResultSet rs) throws SQLException {
        return new Book(rs.getInt("id"), rs.getString("title"),
                        rs.getString("author"), rs.getInt("price"));
    }
}
