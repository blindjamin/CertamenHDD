package usm.cl.certamenhdd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import usm.cl.certamenhdd.model.Libro;
import usm.cl.certamenhdd.repository.LibroRepository;

import java.util.Arrays;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final LibroRepository libroRepository;

    @Autowired
    public DataLoader(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verifica si la colección está vacía antes de insertar
        if (libroRepository.count() == 0) {
            
            // Creamos 15 libros (todos con ISBN válido de 13 caracteres y páginas > 10)
            List<Libro> librosDePrueba = Arrays.asList(
                    new Libro(null, "Cien años de soledad", "Gabriel García Márquez", "9780307474728", 417, "Ficción"),
                    new Libro(null, "El señor de los anillos", "J. R. R. Tolkien", "9788445071404", 1200, "Fantasía"),
                    new Libro(null, "El Hobbit", "J. R. R. Tolkien", "9788445071411", 310, "Fantasía"),
                    new Libro(null, "1984", "George Orwell", "9780451524935", 328, "Ciencia Ficción"),
                    new Libro(null, "Rebelión en la granja", "George Orwell", "9780451526342", 112, "Ficción Política"),
                    new Libro(null, "Dune", "Frank Herbert", "9780441172719", 412, "Ciencia Ficción"),
                    new Libro(null, "El Resplandor", "Stephen King", "9788497593814", 600, "Terror"),
                    new Libro(null, "It", "Stephen King", "9788497593791", 1138, "Terror"),
                    new Libro(null, "Cementerio de animales", "Stephen King", "9788497593821", 480, "Terror"),
                    new Libro(null, "Fundación", "Isaac Asimov", "9788497599243", 255, "Ciencia Ficción"),
                    new Libro(null, "Yo, Robot", "Isaac Asimov", "9788435015250", 253, "Ciencia Ficción"),
                    new Libro(null, "Fahrenheit 451", "Ray Bradbury", "9788497594255", 192, "Ciencia Ficción"),
                    new Libro(null, "Crónicas Marcianas", "Ray Bradbury", "9788445077284", 288, "Ciencia Ficción"),
                    new Libro(null, "Harry Potter y la piedra filosofal", "J. K. Rowling", "9788428336214", 254, "Fantasía"),
                    new Libro(null, "Harry Potter y la cámara secreta", "J. K. Rowling", "9788428336221", 286, "Fantasía")
            );

            // Guardamos la lista completa en MongoDB
            libroRepository.saveAll(librosDePrueba);
            
            System.out.println("=========================================================");
            System.out.println("✅ DataLoader: ¡15 libros de prueba cargados en MongoDB!");
            System.out.println("=========================================================");
        } else {
            System.out.println("=========================================================");
            System.out.println("✅ DataLoader: La base de datos ya contiene libros. No se agregaron nuevos.");
            System.out.println("=========================================================");
        }
    }
}