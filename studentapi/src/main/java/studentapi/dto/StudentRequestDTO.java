package studentapi.dto;



import jakarta.validation.constraints.*;

/**
 * DTO utilisé pour recevoir les données depuis le client (POST / PUT)
 * On n'utilise pas l'entité directement pour garder un bon design
 */
public record StudentRequestDTO(

        /**
         * Prénom obligatoire (pas vide)
         */
        @NotBlank(message = "Le prénom est obligatoire")
        String firstName,

        /**
         * Nom obligatoire
         */
        @NotBlank(message = "Le nom est obligatoire")
        String lastName,

        /**
         * Email obligatoire + format valide
         */
        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Format d'email invalide")
        String email,

        /**
         * Filière obligatoire
         */
        @NotBlank(message = "La filière est obligatoire")
        String major,

        /**
         * Âge obligatoire entre 17 et 100
         */
        @NotNull(message = "L'âge est obligatoire")
        @Min(value = 17, message = "L'âge minimal est 17")
        @Max(value = 100, message = "L'âge maximal est 100")
        Integer age

) {
}