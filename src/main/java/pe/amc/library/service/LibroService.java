package pe.amc.library.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.amc.library.dtos.DatosLibro;
import pe.amc.library.dtos.DatosRespuesta;
import pe.amc.library.model.Autor;
import pe.amc.library.model.Libro;
import pe.amc.library.repositories.AutorRepository;
import pe.amc.library.repositories.LibroRepository;


@Service
@RequiredArgsConstructor
public class LibroService {

    private final ConsumoApiService consumoApi;
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    private final ObjectMapper mapper = new ObjectMapper();


    @Transactional
    public void buscarLibroPorTitulo(String titulo) {

        try {
            String json = consumoApi.obtenerDatos(titulo);

            DatosRespuesta respuesta = mapper.readValue(json, DatosRespuesta.class);

            if (respuesta.resultados() == null || respuesta.resultados().isEmpty()) {
                System.out.println("La API respondió, pero la lista de resultados está vacía para: " + titulo);
                return;
            }
            DatosLibro datos = respuesta.resultados().getFirst();


            if (libroRepository.existsByTitulo(datos.titulo())) {
                System.out.println("No se puede añadir el mismo libro");
                return;
            }


            System.out.printf("""
                            
                            <=========== LIBRO ===========>
                            Título    ==> %s
                            Autor     ==> %s
                            Idioma    ==> %s
                            Descargas ==> %.0f
                            <=============================>
                            """, datos.titulo(), datos.autores().getFirst().nombre(),
                    datos.idiomas().getFirst(), datos.descargas());
            Autor autor = new Autor();
            autor.setNombre(datos.autores().getFirst().nombre());
            autor.setNacimiento(datos.autores().getFirst().nacimiento());
            autor.setDeceso(datos.autores().getFirst().deceso());

            autorRepository.save(autor);

            Libro libro = new Libro();
            libro.setTitulo(datos.titulo());
            libro.setIdioma(datos.idiomas().getFirst());
            libro.setDescargas(datos.descargas());
            libro.setAutor(autor);


            libroRepository.save(libro);

            System.out.println("Libro registrado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al buscar libro.");
        }
    }

    @Transactional(readOnly = true)
    public void Libros() {
        libroRepository.findAll()
                .forEach(l -> System.out.println(l.getTitulo()));
    }

    @Transactional(readOnly = true)
    public void Autores() {
        autorRepository.findAll()
                .forEach(a -> System.out.println(a.getNombre()));
    }

    @Transactional(readOnly = true)
    public void Idioma(String idioma) {
        var libros = libroRepository.findByIdioma(idioma);

        if (libros.isEmpty()) {
            System.out.println("\nNo existen libros registrados en el idioma: '" + idioma + "'");
        } else {
            System.out.println("\n--- Libros en idioma '" + idioma + "' ---");
            libros.forEach(l -> System.out.println("- " + l.getTitulo() + " (Autor: " + l.getAutor().getNombre() + ")"));
            System.out.println("----------------------------------\n");
        }
    }

    @Transactional(readOnly = true)
    public void vivos(Integer year) {

        var autores = autorRepository.vivos(year);

        if (autores.isEmpty()) {
            System.out.printf("No hay autores vivos en el año: %d\n", year);
        } else {
            System.out.println("\n--- Autores vivos en el año " + year + " ---");
            autores.forEach(a -> {
                String deceso = (a.getDeceso() != null) ? a.getDeceso().toString() : "Actualidad";
                System.out.println("- " + a.getNombre() + " (" + a.getNacimiento() + " - " + deceso + ")");
            });
            System.out.println("--------------------------------------\n");
        }
    }
}