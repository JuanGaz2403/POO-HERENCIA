package udla.jgarces.pooh.p1;

public class Persona {
    /**Cuando hay la palabra final en la clase quiere decir que no se puede heredar*/
    /**Asignamos atributos*/
    private String nombre;
    private String apellido;
    private int edad;
    private Genero genero;

    /**Constantes*/
    public static final String CORREO = "na@dominio.edu.ec";

    /**Genero constructores*/

    public Persona() {
    }

    public Persona(String nombre, String apellido, int edad, Genero genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.genero = genero;
    }

    /**Metodos propios de java*/

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }
}
