package re.edu.hackathon.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.hackathon.entity.Book;

public interface BookRepository extends JpaRepository<Book, String> {
    List<Book> findAllByStatusNot(String status);

    boolean existsByIdAndBookCodeNot(Object id, String bookCode);
}
