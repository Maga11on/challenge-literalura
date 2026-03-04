📚 Explorador de Libros - Gutendex API (LiterAlura)
Aplicación de consola desarrollada en Java y Spring Boot que permite consultar y gestionar el catálogo de libros del Proyecto Gutenberg, consumiendo la API pública de Gutendex. El sistema obtiene información de libros y autores, la almacena en una base de datos relacional y ofrece un menú interactivo para realizar búsquedas y listados.

✨ Características principales
Mediante un menú en la consola, el usuario puede:
- Buscar libros por título: Realiza una petición a la API de Gutendex, procesa el JSON y guarda en la base de datos los datos relevantes del libro y su autor, evitando duplicados.
- Mostrar libros registrados: Lista todos los libros almacenados en la base local.
- Mostrar autores registrados: Presenta los autores de los libros previamente consultados.
- Filtrar libros por idioma: Permite visualizar únicamente los libros guardados en un idioma específico (ejemplo: es, en, fr).
- Consultar autores vivos en un año determinado: El usuario ingresa un año y el sistema devuelve qué autores registrados estaban vivos en ese periodo.

🛠️ Tecnologías utilizadas
- Java 21+: Aprovechando características modernas como Records y Text Blocks.
- Spring Boot: Framework principal para configuración e inyección de dependencias.
- Spring Data JPA / Hibernate: Para el mapeo objeto-relacional y persistencia.
- PostgreSQL: Base de datos relacional utilizada para almacenar la información.
- Java HttpClient: Cliente HTTP para consumir la API externa.
- Jackson (ObjectMapper): Librería para deserializar y manejar datos JSON.
- Lombok: Reducción de código repetitivo mediante anotaciones.
- Docker: Entorno para levantar la base de datos local de forma rápida y reproducible.

🚀 Instalación y ejecución
Clona el repositorio y accede al proyecto:
git clone https://github.com/Maga11on/Challenge-Literalura.git
cd Challenge-Literalura

Crear BD literalura en PostgresSQL 

📖 Ejemplos de uso
Al ejecutar la aplicación, se muestra un menú interactivo en la consola:
[1] -> Buscar libro por título
[2] -> Lista libros
[3] -> Lista autores
[4] -> Lista libros por idioma
[5] -> Autores vivos en un año
[0] -> Salir


🔍 1. Buscar libro por título
El usuario ingresa un título, por ejemplo:
Ingrese el título del libro: Don Quijote


La aplicación consulta la API de Gutendex, guarda el libro y su autor en la base de datos, y muestra:
Libro encontrado: Don Quijote de la Mancha
Autor: Miguel de Cervantes Saavedra
Idioma: es



📚 2. Listar libros registrados
Libros en la base de datos:
- Don Quijote de la Mancha (es)
- Pride and Prejudice (en)



👩‍💻 3. Listar autores registrados
Autores registrados:
- Miguel de Cervantes Saavedra
- Jane Austen



🌍 4. Listar libros por idioma
Ingrese el idioma (ej. es, en, fr): en
Libros en inglés:
- Pride and Prejudice
- Moby Dick



🕰️ 5. Autores vivos en un año
Ingrese el año: 1800
Autores vivos en 1800:
- Jane Austen (1775 - 1817)




