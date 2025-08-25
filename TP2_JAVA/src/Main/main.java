package Main;

import Entidades.Curso;
import Entidades.Estudiante;

public class main {
    public static void main(String[] args) {
        // Crear curso
        Curso curso1 = new Curso("Analisis Matemático", "Prof. Gustavo Ruiz");

        // Crear estudiantes
        Estudiante e1 = new Estudiante("Juan", 20, "Ingeniería en Sistemas");
        Estudiante e2 = new Estudiante("María", 22, "Ingeniería en Sistemas");
        Estudiante e3 = new Estudiante("Pedro", 19, "Ingeniería en Sistemas");

        // Agregarlos al curso
        curso1.agregarEstudiante(e1);
        curso1.agregarEstudiante(e2);
        curso1.agregarEstudiante(e3);

        // Mostrar curso
        System.out.println(curso1);
    }
}
