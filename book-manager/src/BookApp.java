import java.util.List;
import java.util.Scanner;

/**
 * 도서 관리 콘솔 프로그램 (CRUD)
 * 기본: 인메모리 모드 / --oracle 옵션: Oracle DB 모드
 */
public class BookApp {
    private final BookDao dao;
    private final Scanner sc = new Scanner(System.in);

    public BookApp(BookDao dao) {
        this.dao = dao;
    }

    public static void main(String[] args) {
        boolean useOracle = args.length > 0 && args[0].equals("--oracle");
        BookDao dao = useOracle ? new OracleBookDao() : new MemoryBookDao();
        System.out.println("[모드] " + (useOracle ? "Oracle DB" : "인메모리(테스트)"));
        new BookApp(dao).run();
    }

    public void run() {
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": list(); break;
                case "2": register(); break;
                case "3": edit(); break;
                case "4": remove(); break;
                case "0":
                    System.out.println("프로그램을 종료합니다.");
                    return;
                default:
                    System.out.println("잘못된 입력입니다. 다시 선택하세요.");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("===== 도서 관리 프로그램 =====");
        System.out.println("1. 도서 목록");
        System.out.println("2. 도서 등록");
        System.out.println("3. 도서 수정");
        System.out.println("4. 도서 삭제");
        System.out.println("0. 종료");
        System.out.print("선택 > ");
    }

    private void list() {
        List<Book> books = dao.findAll();
        System.out.println("\nID   | 제목                 | 저자       | 가격");
        System.out.println("---------------------------------------------------");
        if (books.isEmpty()) {
            System.out.println("등록된 도서가 없습니다.");
            return;
        }
        books.forEach(System.out::println);
    }

    private void register() {
        System.out.print("제목 > ");
        String title = sc.nextLine().trim();
        System.out.print("저자 > ");
        String author = sc.nextLine().trim();
        int price = readInt("가격 > ");
        if (title.isEmpty()) {
            System.out.println("제목은 비워둘 수 없습니다.");
            return;
        }
        int id = dao.insert(title, author, price);
        System.out.println("등록 완료 (ID: " + id + ")");
    }

    private void edit() {
        int id = readInt("수정할 도서 ID > ");
        Book book = dao.findById(id);
        if (book == null) {
            System.out.println("해당 ID의 도서가 없습니다.");
            return;
        }
        System.out.print("새 제목 (엔터 시 유지: " + book.getTitle() + ") > ");
        String title = sc.nextLine().trim();
        System.out.print("새 저자 (엔터 시 유지: " + book.getAuthor() + ") > ");
        String author = sc.nextLine().trim();
        System.out.print("새 가격 (엔터 시 유지: " + book.getPrice() + ") > ");
        String priceStr = sc.nextLine().trim();

        if (!title.isEmpty()) book.setTitle(title);
        if (!author.isEmpty()) book.setAuthor(author);
        if (!priceStr.isEmpty()) {
            try {
                book.setPrice(Integer.parseInt(priceStr));
            } catch (NumberFormatException e) {
                System.out.println("가격은 숫자여야 합니다. 가격은 유지됩니다.");
            }
        }
        System.out.println(dao.update(book) ? "수정 완료" : "수정 실패");
    }

    private void remove() {
        int id = readInt("삭제할 도서 ID > ");
        System.out.println(dao.delete(id) ? "삭제 완료" : "해당 ID의 도서가 없습니다.");
    }

    /** 숫자가 나올 때까지 재입력 받는 헬퍼 */
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("숫자를 입력하세요.");
            }
        }
    }
}
