package com.example.Proyecto1.Controller;

import com.example.Proyecto1.Models.Curso;
import com.example.Proyecto1.Repository.CursoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;
import java.util.stream.*;
@Controller
public class CursoController {

    private final CursoRepository repo;

    public CursoController(CursoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }


    @GetMapping("/consulta1")
    public String consulta1(Model model) {
        String resultado = String.join(", ",
                repo.getCurso1().getNombre(),
                repo.getCurso2().getNombre(),
                repo.getCurso3().getNombre(),
                repo.getCurso4().getNombre(),
                repo.getCurso5().getNombre(),
                repo.getCurso6().getNombre(),
                repo.getCurso7().getNombre(),
                repo.getCurso8().getNombre(),
                repo.getCurso9().getNombre(),
                repo.getCurso10().getNombre()
        );
        model.addAttribute("resultado", resultado);
        return "consulta1";
    }


    @GetMapping("/consulta2")
    public String consulta2(Model model) {
        int[] counts = new int[] {
                repo.getCurso1().contarEstudiantes(),
                repo.getCurso2().contarEstudiantes(),
                repo.getCurso3().contarEstudiantes(),
                repo.getCurso4().contarEstudiantes(),
                repo.getCurso5().contarEstudiantes(),
                repo.getCurso6().contarEstudiantes(),
                repo.getCurso7().contarEstudiantes(),
                repo.getCurso8().contarEstudiantes(),
                repo.getCurso9().contarEstudiantes(),
                repo.getCurso10().contarEstudiantes()
        };

        int suma = java.util.Arrays.stream(counts).sum();
        int min = java.util.Arrays.stream(counts).min().orElse(0);
        int max = java.util.Arrays.stream(counts).max().orElse(0);
        double promedio = (double) suma / counts.length;

        model.addAttribute("conteo", counts.length);
        model.addAttribute("suma", suma);
        model.addAttribute("promedio", promedio);
        model.addAttribute("min", min);
        model.addAttribute("max", max);
        return "consulta2";
    }



    @GetMapping("/consulta3")
    public String consulta3(Model model) {
        String estudiantes = String.join(", ",
                repo.getCurso1().listarEstudiantes(),
                repo.getCurso2().listarEstudiantes(),
                repo.getCurso3().listarEstudiantes(),
                repo.getCurso4().listarEstudiantes(),
                repo.getCurso5().listarEstudiantes(),
                repo.getCurso6().listarEstudiantes(),
                repo.getCurso7().listarEstudiantes(),
                repo.getCurso8().listarEstudiantes(),
                repo.getCurso9().listarEstudiantes(),
                repo.getCurso10().listarEstudiantes()
        );
        model.addAttribute("estudiantes", estudiantes);
        return "consulta3";
    }


    @GetMapping("/consulta4")
    public String consulta4(Model model) {
        Curso[] cursos = new Curso[] {
                repo.getCurso1(), repo.getCurso2(), repo.getCurso3(),
                repo.getCurso4(), repo.getCurso5(), repo.getCurso6(),
                repo.getCurso7(), repo.getCurso8(), repo.getCurso9(),
                repo.getCurso10()
        };

        boolean haySinEst = java.util.Arrays.stream(cursos)
                .anyMatch(c -> c.getEstudiantes().isEmpty());

        boolean hayCursosConMasDeUno = java.util.Arrays.stream(cursos)
                .anyMatch(c -> c.getEstudiantes().size() > 1);

        boolean ningunCursoConMasDeTres = java.util.Arrays.stream(cursos)
                .noneMatch(c -> c.getEstudiantes().size() > 3);

        model.addAttribute("hayCursosSinEstudiantes", haySinEst);
        model.addAttribute("hayCursosConMasDeUno", hayCursosConMasDeUno);
        model.addAttribute("ningunCursoConMasDeTres", ningunCursoConMasDeTres);
        return "consulta4";
    }
    


    @GetMapping("/consulta5")
    public String consulta5(Model model) {
        Curso[] cursos = new Curso[] {
                repo.getCurso1(), repo.getCurso2(), repo.getCurso3(),
                repo.getCurso4(), repo.getCurso5(), repo.getCurso6(),
                repo.getCurso7(), repo.getCurso8(), repo.getCurso9(),
                repo.getCurso10()
        };

        Curso cursoMax = Arrays.stream(cursos)

                .flatMap(curso -> Collections.nCopies(curso.contarEstudiantes(), curso).stream())
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        model.addAttribute("cursoMasEstudiantes", cursoMax);
        return "consulta5";
    }

}
