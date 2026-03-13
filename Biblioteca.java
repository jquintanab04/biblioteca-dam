import java.util.LinkedList;

public class Biblioteca {

    private LinkedList<Libro> libros;


    public Biblioteca() {
        this.libros = new LinkedList<>();
    }


    public void agregarLibro(Libro l) {
        libros.add(l);
    }


    public void mostrarLibros() {
        for (Libro l: libros) {
            System.out.println(libros);
        }
    }


    public void prestarLibro(Libro l) {
        libros.remove(l);
    }


    public void devolverLibro(Libro l) {
        libros.add(l);
    }


}
