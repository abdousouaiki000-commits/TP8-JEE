package studentapi.service;




import org.springframework.stereotype.Service;
import studentapi.dto.StudentRequestDTO;
import studentapi.dto.StudentResponseDTO;
import studentapi.entity.Student;
import studentapi.exception.ResourceNotFoundException;
import studentapi.mapper.StudentMapper;
import studentapi.repository.StudentRepository;

import java.util.List;

/**
 * Service = couche logique métier
 */
@Service
public class StudentService {

    // accès à la base de données
    private final StudentRepository studentRepository;

    // conversion DTO <-> Entity
    private final StudentMapper studentMapper;

    /**
     * Injection de dépendances via constructeur
     */
    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    /**
     * Ajouter un étudiant (POST)
     */
    public StudentResponseDTO addStudent(StudentRequestDTO dto) {

        // convertir DTO -> Entity
        Student student = studentMapper.toEntity(dto);

        // sauvegarder en base
        Student savedStudent = studentRepository.save(student);

        // retourner DTO de réponse
        return studentMapper.toResponseDTO(savedStudent);
    }

    /**
     * Récupérer tous les étudiants (GET)
     */
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toResponseDTO) // conversion
                .toList();
    }

    /**
     * Récupérer un étudiant par ID (GET /{id})
     */
    public StudentResponseDTO getStudentById(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id)
                );

        return studentMapper.toResponseDTO(student);
    }

    /**
     * Modifier un étudiant (PUT)
     */
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {

        // vérifier existence
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id)
                );

        // mise à jour des champs
        studentMapper.updateEntityFromDTO(dto, student);

        // sauvegarde
        Student updatedStudent = studentRepository.save(student);

        return studentMapper.toResponseDTO(updatedStudent);
    }

    /**
     * Supprimer un étudiant (DELETE)
     */
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id)
                );

        studentRepository.delete(student);
    }
}
