package studentapi.exception;


/**
 * Exception personnalisée pour indiquer
 * qu'une ressource (ex: étudiant) n'existe pas
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructeur avec message
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
