public class PersonNotFoundException extends HospitalException {
    private final int searchedId;

    public PersonNotFoundException(String role, int id) {
        super(role + " avec l'ID " + id + " est introuvable.");
        this.searchedId = id;
    }

    public int getSearchedId() {
        return searchedId;
    }
}