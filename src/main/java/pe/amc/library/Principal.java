package pe.amc.library;

import org.springframework.stereotype.Component;
import pe.amc.library.service.LibroService;

import java.util.Scanner;

@Component
public class Principal {

    private final LibroService libroService;
    private Scanner teclado = new Scanner(System.in);

    public Principal(LibroService libroService) {
        this.libroService = libroService;
    }

    public void menu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("""
            [1] -> Buscar libro por título
            [2] -> Lista libros
            [3] -> Lista autores
            [4] -> Lista libros por idioma
            [5] -> Autores vivos en un año
            [0] -> Salir
            """);

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine(); // limpiar buffer
            } else {
                System.out.println("⚠️ Ingresa solo números válidos.");
                teclado.nextLine(); // descartar entrada inválida
                continue; // volver al inicio del while
            }

            switch (opcion) {
                case 1 -> buscarLibro();
                case 2 -> libroService.Libros();
                case 3 -> libroService.Autores();
                case 4 -> lstIdioma();
                case 5 -> vivos();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("⚠️ Opción no válida.");
            }
        }

    }

    private void buscarLibro() {
        System.out.println("Capture el  título:");
        String titulo = teclado.nextLine();
        libroService.buscarLibroPorTitulo(titulo);
    }

    private void lstIdioma() {
        System.out.println("Capture el idioma (ej: en, es):");
        String idioma = teclado.nextLine();
        libroService.Idioma(idioma);
    }

    private void vivos() {
        System.out.println("Capture el año:");
        Integer anio = teclado.nextInt();
        libroService.vivos(anio);
    }
}