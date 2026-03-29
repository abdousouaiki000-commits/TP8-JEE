package studentapi.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import studentapi.entity.Student;

import java.util.Optional;

/**
 * Repository pour gérer l'accès à la base de données
 * pour l'entité Student
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Rechercher un étudiant par email
     * Spring crée automatiquement la requête SQL
     */
    Optional<Student> findByEmail(String email);

    /**
     * Vérifier si un email existe déjà
     * Retourne true si trouvé, sinon false
     */
    boolean existsByEmail(String email);
}