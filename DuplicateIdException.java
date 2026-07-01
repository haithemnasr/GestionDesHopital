public class DuplicateIdException extends HospitalException {
    public DuplicateIdException(String role, int id) {
        super(role + " avec l'ID " + id + " existe deja.");
    }
}
