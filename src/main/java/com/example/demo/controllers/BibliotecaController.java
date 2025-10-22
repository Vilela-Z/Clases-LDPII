package com.example.demo.controllers;


import com.example.demo.model.Libro;
import com.example.demo.model.Editorial;
import com.example.demo.service.BibliotecaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/biblioteca")
public class BibliotecaController {

    @Autowired
    private BibliotecaService bibliotecaService;

  
    @GetMapping("/libros")
    public String listarLibros(Model model) {
        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList"; 
    }

 
    @GetMapping("/libros/registrar")
    public String mostrarFormularioRegistro(Model model) {
        List<Editorial> editoriales = bibliotecaService.listarEditoriales();
        model.addAttribute("editoriales", editoriales);
        return "libroRegister";
    }

    @PostMapping("/libros/registrar")
    public String registrarLibro(@RequestParam("titulo") String titulo,
                                 @RequestParam("autor") String autor,
                                 @RequestParam("anioPublicacion") int anio,
                                 @RequestParam("idEditorial") Long idEditorial,
                                 Model model) {

        Editorial editorial = bibliotecaService.buscarEditorialPorId(idEditorial).orElse(null);
        if (editorial == null) {
            model.addAttribute("error", "Editorial no encontrada");
            return "error";
        }

        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setAnioPublicacion(anio);
        libro.setEditorial(editorial);

        bibliotecaService.guardarLibro(libro);

        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList";
    }

  
    @GetMapping("/libros/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Long id, Model model) {
        Libro libro = bibliotecaService.buscarLibroPorId(id).orElse(null);
        if (libro == null) {
            model.addAttribute("error", "Libro no encontrado");
            return "error";
        }
        List<Editorial> editoriales = bibliotecaService.listarEditoriales();
        model.addAttribute("libro", libro);
        model.addAttribute("editoriales", editoriales);
        return "libroEdit";
    }

    @PostMapping("/libros/editar")
    public String actualizarLibro(@RequestParam("id") Long id,
                                  @RequestParam("titulo") String titulo,
                                  @RequestParam("autor") String autor,
                                  @RequestParam("anioPublicacion") int anio,
                                  @RequestParam("idEditorial") Long idEditorial,
                                  Model model) {

        Libro libro = bibliotecaService.buscarLibroPorId(id).orElse(null);
        if (libro == null) {
            model.addAttribute("error", "Libro no encontrado");
            return "error";
        }

        Editorial editorial = bibliotecaService.buscarEditorialPorId(idEditorial).orElse(null);
        if (editorial == null) {
            model.addAttribute("error", "Editorial no encontrada");
            return "error";
        }

        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setAnioPublicacion(anio);
        libro.setEditorial(editorial);

        bibliotecaService.guardarLibro(libro);

        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList";
    }


    @GetMapping("/libros/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id, Model model) {
        bibliotecaService.eliminarLibro(id);
        List<Libro> libros = bibliotecaService.listarLibros();
        model.addAttribute("libros", libros);
        return "libroList";
    }
}

