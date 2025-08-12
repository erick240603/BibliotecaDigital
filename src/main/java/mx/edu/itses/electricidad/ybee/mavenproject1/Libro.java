package mx.edu.itses.electricidad.ybee.mavenproject1;

public class Libro {
    String titulo;
    String autor;
    int ano;

    static int contadorLibros = 0;

    public Libro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        contadorLibros++;
    }
}
