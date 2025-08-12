package mx.edu.itses.electricidad.ybee.mavenproject1;

public class BibliotecaDigital {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);
        Libro libro2 = new Libro("El Señor de los Anillos", "J.R.R. Tolkien", 1954);

        Biblioteca miBiblioteca = new Biblioteca();

        miBiblioteca.agregarLibro(libro1);
        miBiblioteca.agregarLibro(libro2);

        System.out.println("Total de libros registrados: " + Libro.contadorLibros);
    }    
}
