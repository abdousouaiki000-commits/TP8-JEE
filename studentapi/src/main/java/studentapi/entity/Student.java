package studentapi.entity;


import jakarta.persistence.*;

/**
 * Cette classe représente l'entité Student.
 * Elle sera liée à une table dans la base de données.
 */
@Entity // indique que cette classe est une entité JPA
@Table(name = "students") // nom de la table dans MySQL
public class Student {

    /**
     * Clé primaire de la table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // ID auto-incrémenté dans la base
    private Long id;

    /**
     * Prénom de l'étudiant
     */
    @Column(nullable = false, length = 100)
    private String firstName;

    /**
     * Nom de l'étudiant
     */
    @Column(nullable = false, length = 100)
    private String lastName;

    /**
     * Email unique pour chaque étudiant
     */
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    /**
     * Filière (ex: Informatique, Math...)
     */
    @Column(nullable = false, length = 100)
    private String major;

    /**
     * Âge de l'étudiant
     */
    @Column(nullable = false)
    private Integer age;

    /**
     * Constructeur vide (OBLIGATOIRE pour JPA)
     */
    public Student() {
    }

    /**
     * Constructeur avec paramètres
     */
    public Student(Long id, String firstName, String lastName, String email, String major, Integer age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.major = major;
        this.age = age;
    }

    // ===== GETTERS & SETTERS =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}