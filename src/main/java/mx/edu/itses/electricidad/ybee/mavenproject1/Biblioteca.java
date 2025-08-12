package mx.edu.itses.electricidad.ybee.mavenproject1;

public class Biblioteca {
    Libro ultimoLibroAgregado;
    
    public Biblioteca() {
        this.ultimoLibroAgregado = null; 
    }

    public void agregarLibro(Libro libro) {
        this.ultimoLibroAgregado = libro;
        System.out.println("Libro: " + libro.titulo + ", agregado a la biblioteca.");
    }
    
    public void mostrarUltimoLibro() {
        if (this.ultimoLibroAgregado != null) {
            System.out.println("Último libro agregado:");
            System.out.println("Título: " + ultimoLibroAgregado.titulo);
            System.out.println("Autor: " + ultimoLibroAgregado.autor);
        } else {
            System.out.println("No hay libros en la biblioteca.");
        }
    }
}