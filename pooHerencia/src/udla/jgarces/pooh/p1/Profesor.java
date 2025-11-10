package udla.jgarces.pooh.p1;

public class Profesor extends Persona{
    /**Asignar atributos*/
    private Materia materia;

    /**Constructores*/
    public Profesor() {
    }

    public Profesor(String nombre, String apellido, int edad, String genero, Materia materia) {
        super(nombre, apellido, edad, genero);
        this.materia = materia;
    }

    /**Metodos propios de java*/
    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }
}
