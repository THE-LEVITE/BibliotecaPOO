package biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean prestado;


    public Libro(String autor, String titulo, String isbn) {
        this.autor = autor;
        this.prestado = false;
        this.titulo = titulo;
        this.isbn = isbn;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void prestar(){
        if(!prestado){
            prestado = true;
            System.out.println("El libro '"+titulo+"' ha sido prestado");

        }else{
            System.out.println("El libro '"+titulo+"' ha sido prestado");
        }
    }


    public void devolver(){
        if(prestado){
            prestado = false;
            System.out.println("El libro '"+titulo+"' ha sido devuelto");
        }else{
            System.out.println("El libro '"+titulo+"' no esta prestado");
        }
    }

    public void mostrarInfo(){
        System.out.println("Titulo: "+titulo+", Autor: "+autor+", ISBN: "+isbn+", Pretado: "+prestado);
    }
}
