package studentapi.dto;

/**
 * DTO utilisé pour envoyer les données au client (réponse API)
 */
public record StudentResponseDTO(

        /**
         * Identifiant de l'étudiant (généré par la base)
         */
        Long id,

        /**
         * Prénom
         */
        String firstName,

        /**
         * Nom
         */
        String lastName,

        /**
         * Email
         */
        String email,

        /**
         * Filière
         */
        String major,

        /**
         * Âge
         */
        Integer age

) {
}