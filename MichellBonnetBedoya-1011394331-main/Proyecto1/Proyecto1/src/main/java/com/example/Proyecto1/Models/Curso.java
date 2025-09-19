package com.example.Proyecto1.Models;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Curso {

    private String nombre;
    private String profesor;
    private List<Estudiante> estudiantes = new ArrayList<>();

    public Curso(String nombre, String profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
    }

    public String getNombre() {
        return nombre; }
    public String getProfesor() {
        return profesor; }
    public List<Estudiante> getEstudiantes() {
        return estudiantes; }

    public void agregarEstudiante(Estudiante e) { estudiantes.add(e); }

    public Estudiante getEstudiante() {
        return estudiantes.isEmpty() ? null : estudiantes.get(0);
    }

    public int contarEstudiantes() { return estudiantes.size(); }

    public String infoConEstudiante() {
        return nombre + " - " + profesor + " - Estudiantes: " + estudiantes.size();
    }


    public String listarEstudiantes() {
        return estudiantes.stream()
                .map(Estudiante::getNombre)
                .collect(Collectors.joining(", "));
    }
}
