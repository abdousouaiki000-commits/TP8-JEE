package studentapi.mapper;


import org.springframework.stereotype.Component;
import studentapi.dto.StudentRequestDTO;
import studentapi.dto.StudentResponseDTO;
import studentapi.entity.Student;

/**
 * Mapper pour convertir :
 * DTO -> Entity
 * Entity -> DTO
 */
@Component // permet à Spring de gérer cette classe automatiquement
public class StudentMapper {

    /**
     * Convertir un DTO (request) vers une entité
     * utilisé lors d'un POST
     */
    public Student toEntity(StudentRequestDTO dto) {
        Student student = new Student();

        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        student.setMajor(dto.major());
        student.setAge(dto.age());

        return student;
    }

    /**
     * Convertir une entité vers un DTO de réponse
     * utilisé pour envoyer les données au client
     */
    public StudentResponseDTO toResponseDTO(Student student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getMajor(),
                student.getAge()
        );
    }

    /**
     * Mettre à jour une entité existante avec un DTO
     * utilisé lors d'un PUT (update)
     */
    public void updateEntityFromDTO(StudentRequestDTO dto, Student student) {

        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        student.setMajor(dto.major());
        student.setAge(dto.age());
    }
}
