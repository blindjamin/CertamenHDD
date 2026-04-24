package usm.cl.certamenhdd.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import usm.cl.certamenhdd.model.Libro;
import usm.cl.certamenhdd.repository.LibroRepository;

import java.util.List;

/**
 * Esta clase es un RestController, el corazón de tu API.
 * Se encarga de recibir las peticiones HTTP que envía el cliente (Postman, Frontend, etc.), 
 * delegarlas al repositorio o servicio y retornar la respuesta final.
 */
@RestController // Define a la clase como Controlador y automatiza las respuestas en formato JSON.
@RequestMapping // (Opcional) Podemos definir una ruta base aquí, pero dado que hay 2 rutas principales, las pondremos individuales.
public class LibroController {

    // Final asegura que la dependencia inyectada por Spring (el repositorio de MongoDB) no pueda cambiarse después.
    private final LibroRepository libroRepository;

    @Autowired // Spring Inyecta automáticamente la conexión al crear la instancia del Controlador.
    public LibroController(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    /**
     * Endpoint 1: GET /libros (Obtener Todos + Búsqueda)
     * Verbo HTTP adecuado: GET (para obtener recursos).
     * Retorna una lista completa si no viene parámetro 'search'. Si viene, busca similitudes en Título o Autor.
     * Ejemplo de uso: http://localhost:8080/libros?search=tolkien
     */
    @GetMapping("/libros")
    public ResponseEntity<List<Libro>> obtenerLibros(@RequestParam(required = false) String search) {
        List<Libro> libros;
        // Si mandaron algo para buscar, filtramos...
        if (search != null && !search.trim().isEmpty()) {
            libros = libroRepository.findByTituloOrAutorContainingIgnoreCase(search);
        } else {
            // ...sino, devolvemos todo el catálogo disponible.
            libros = libroRepository.findAll();
        }
        // Devuelve HTTP 200 OK con la lista JSON en el cuerpo.
        return ResponseEntity.ok(libros);
    }

    /**
     * Endpoint 2: POST /crearLibro (Registrar Libro Nuevo)
     * Verbo HTTP adecuado: POST (para crear nuevos recursos).
     * Importante: Spring toma el cuerpo de la petición (JSON) y lo transforma a un objeto de tipo Libro (@RequestBody).
     * Además, @Valid ejecuta todas las validaciones definidas en la clase modelo Libro. Si el ISBN es corto o nulo, 
     * Spring cancela la acción aquí y devuelve HTTP 400 Bad Request por defecto.
     */
    @PostMapping("/crearLibro")
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody Libro libro) {
        // Guarda el libro en MongoDB usando el repositorio. Nos devuelve el objeto, ya con el ID único asignado por Mongo.
        Libro libroGuardado = libroRepository.save(libro);
        // Devuelve HTTP 201 Created, que es el estándar REST al crear un nuevo elemento.
        return ResponseEntity.status(HttpStatus.CREATED).body(libroGuardado);
    }

    /**
     * Endpoint 3: GET /libros/{autor} (Búsqueda Exacta por Autor)
     * Verbo HTTP adecuado: GET (para consultar recursos).
     * Usa @PathVariable para que Spring capture de la URL todo lo que venga en el lugar de {autor}.
     * Ejemplo de uso: http://localhost:8080/libros/Stephen King
     */
    @GetMapping("/libros/{autor}")
    public ResponseEntity<List<Libro>> obtenerLibrosPorAutorExacto(@PathVariable String autor) {
        // Llama al repositorio para traer solo los libros de ese autor (Coincidencia exacta por nombre de método findByAutor).
        List<Libro> librosDelAutor = libroRepository.findByAutor(autor);
        
        // Retornamos 200 OK y la lista vacía si no existe, o llena si existen libros. 
        // (Otra opción en REST puro es 404 Not Found si está vacía, pero devolver un array vacío con 200 es aceptable para búsquedas).
        return ResponseEntity.ok(librosDelAutor);
    }
}
