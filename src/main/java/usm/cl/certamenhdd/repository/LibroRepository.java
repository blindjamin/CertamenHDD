package usm.cl.certamenhdd.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import usm.cl.certamenhdd.model.Libro;

import java.util.List;

/**
 * Este es nuestro "Data Access Object" o Repository. 
 * Esta interfaz maneja la comunicación directa con MongoDB.
 * Al extender de MongoRepository, Spring Boot automáticamente nos regala todos los métodos
 * básicos (save, findById, findAll, delete, etc.) sin tener que programarlos nosotros.
 */
@Repository // Indica a Spring que esta interfaz es un componente de persistencia de datos y debe inyectarlo donde se requiera.
public interface LibroRepository extends MongoRepository<Libro, String> { // Recibe el Modelo y el tipo de dato del @Id (String)

    // Esta es una búsqueda personalizada o Custom Query.
    // Usamos $regex (Expresiones regulares de MongoDB) para buscar que el título o el autor
    // contengan un pedacito de lo que le pasamos en "search". El "?0" indica el primer parámetro que pasamos (search).
    // El $options: 'i' lo hace "case-insensitive", de modo que si pasas "anillo", encontrará "Señor de los Anillos".
    @Query("{ '$or': [ { 'titulo': { $regex: ?0, $options: 'i' } }, { 'autor': { $regex: ?0, $options: 'i' } } ] }")
    List<Libro> findByTituloOrAutorContainingIgnoreCase(String search);

    // Endpoint 3: Spring Data sabe construir queries automáticamente a partir del nombre del método.
    // Al llamarlo "findByAutor", buscará en MongoDB una coincidencia EXACTA en el campo "autor".
    List<Libro> findByAutor(String autor);
}
