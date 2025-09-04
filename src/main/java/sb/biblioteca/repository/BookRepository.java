package sb.biblioteca.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import sb.biblioteca.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
