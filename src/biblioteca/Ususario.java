package biblioteca;

public class Ususario {
    private String nombre;
    private String id;


    public Ususario(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void prestarlibro(Libro libro) {
        System.out.println(nombre+" intenta prestar el libro");


        libro.prestar();



    }

}
