package studentapi.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import studentapi.dto.StudentRequestDTO;
import studentapi.dto.StudentResponseDTO;
import studentapi.service.StudentService;

import java.util.List;

/**
 * Controller REST pour gérer les requêtes HTTP
 */
@RestController
@RequestMapping("/api/students") // URL de base
public class StudentController {

    private final StudentService studentService;

    /**
     * Injection du service
     */
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * POST : Ajouter un étudiant
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // retourne 201
    public StudentResponseDTO addStudent(
            @Valid @RequestBody StudentRequestDTO dto) {

        return studentService.addStudent(dto);
    }

    /**
     * GET : récupérer tous les étudiants
     */
    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {
        return studentService.getAllStudents();
    }

    /**
     * GET : récupérer un étudiant par ID
     */
    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(
            @PathVariable Long id) {

        return studentService.getStudentById(id);
    }

    /**
     * PUT : modifier un étudiant
     */
    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO dto) {

        return studentService.updateStudent(id, dto);
    }

    /**
     * DELETE : supprimer un étudiant
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // retourne 204
    public void deleteStudent(
            @PathVariable Long id) {

        studentService.deleteStudent(id);
    }
}