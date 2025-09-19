package com.example.Proyecto1.Repository;

import com.example.Proyecto1.Models.Curso;
import com.example.Proyecto1.Models.Estudiante;
import org.springframework.stereotype.Repository;

@Repository
public class CursoRepository {

    private Curso curso1, curso2, curso3, curso4, curso5;
    private Curso curso6, curso7, curso8, curso9, curso10;

    public CursoRepository() {

        curso1 = new Curso("Matemáticas", "Profe A");
        curso2 = new Curso("Historia", "Profe B");
        curso3 = new Curso("Física", "Profe C");
        curso4 = new Curso("Química", "Profe D");
        curso5 = new Curso("Lengua", "Profe E");


        curso6 = new Curso("Biología", "Profe F");
        curso7 = new Curso("Arte", "Profe G");
        curso8 = new Curso("Geografía", "Profe H");
        curso9 = new Curso("Música", "Profe I");
        curso10 = new Curso("Informática", "Profe J");


        curso1.agregarEstudiante(new Estudiante("Juan", 20));
        curso1.agregarEstudiante(new Estudiante("Ana", 22));

        curso2.agregarEstudiante(new Estudiante("Pedro", 21));

        curso3.agregarEstudiante(new Estudiante("Lucía", 19));

        curso4.agregarEstudiante(new Estudiante("Luis", 23));

        curso5.agregarEstudiante(new Estudiante("Marta", 20));


        curso6.agregarEstudiante(new Estudiante("Sofía", 21));
        curso6.agregarEstudiante(new Estudiante("Diego", 22));

        curso7.agregarEstudiante(new Estudiante("Valeria", 20));

        curso8.agregarEstudiante(new Estudiante("Carlos", 24));
        curso8.agregarEstudiante(new Estudiante("Elena", 21));

        curso9.agregarEstudiante(new Estudiante("Miguel", 23));

        curso10.agregarEstudiante(new Estudiante("Isabel", 22));
        curso10.agregarEstudiante(new Estudiante("Tomás", 20));
    }


    public Curso getCurso1() { return curso1; }
    public Curso getCurso2() { return curso2; }
    public Curso getCurso3() { return curso3; }
    public Curso getCurso4() { return curso4; }
    public Curso getCurso5() { return curso5; }
    public Curso getCurso6() { return curso6; }
    public Curso getCurso7() { return curso7; }
    public Curso getCurso8() { return curso8; }
    public Curso getCurso9() { return curso9; }
    public Curso getCurso10() { return curso10; }
}
