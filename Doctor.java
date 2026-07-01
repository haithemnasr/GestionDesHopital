public class Doctor extends Person {

    public enum Specialty {
        CARDIOLOGIE, NEUROLOGIE, PEDIATRIE, CHIRURGIE, GENERALE
    }

    private Specialty specialty;

    private static int totalDoctors = 0;

    public Doctor(int id, String name, int age, Specialty specialty) {
        super(id, name, age);
        this.specialty = specialty;
    }


    public Doctor(int id, String name, int age, String specialtyStr) {
        super(id, name, age);
        try {
            this.specialty = Specialty.valueOf(specialtyStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            this.specialty = Specialty.GENERALE;
        }
    }
    static void incrementCounter() { totalDoctors++; }

    public Specialty getSpecialty()          { return specialty; }
    public static int getTotalDoctors()      { return totalDoctors; }

    @Override
    public String getCategory() { return "Medical"; }

    @Override
    public String getRole() { return "Docteur"; }

    @Override
    public String toString() {
        return super.toString() + " | Specialite: " + specialty;
    }
}
