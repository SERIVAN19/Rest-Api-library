package sb.biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sb.biblioteca.entity.Library;

public interface LibraryRepository extends JpaRepository<Library, Integer> {
}
