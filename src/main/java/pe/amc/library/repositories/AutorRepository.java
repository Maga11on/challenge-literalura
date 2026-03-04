package pe.amc.library.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import pe.amc.library.model.Autor;

import java.util.List;

public interface AutorRepository extends CrudRepository<Autor, Long> {

    @Query("""
            SELECT a FROM autor a
            WHERE a.nacimiento <= :year
            AND (a.deceso IS NULL OR a.deceso >= :year)
            """)
    List<Autor> vivos(Integer year);
}
