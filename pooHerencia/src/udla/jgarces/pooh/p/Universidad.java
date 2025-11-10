package udla.jgarces.pooh.p;

import udla.jgarces.pooh.p1.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Universidad {
    public static void main(String[] args) {

        Alumno alumno = new Alumno();
        Profesor profesor = new Profesor();
        Persona persona = new Persona();


        alumno.setNombre("Julio");
        alumno.setApellido("Jaramillo");

        profesor.setMateria(Materia.ESTADISTICA);

        persona.setGenero(Genero.FEMENINO);
    }
}