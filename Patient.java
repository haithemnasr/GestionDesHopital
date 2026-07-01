public class Patient extends Person {

    private String illness;
    private String bloodType;
    private static int totalPatients = 0;

    public Patient(int id, String name, int age, String illness) {
        super(id, name, age);
        this.illness = illness;
        this.bloodType = "Inconnu";
    }


    public Patient(int id, String name, int age, String illness, String bloodType) {
        super(id, name, age);
        this.illness = illness;
        this.bloodType = bloodType;
    }
    static void incrementCounter() { totalPatients++; }

    public String getIllness()           { return illness; }
    public void setIllness(String ill)   { this.illness = ill; }
    public String getBloodType()         { return bloodType; }
    public static int getTotalPatients() { return totalPatients; }

    @Override
    public String getCategory() { return "Patient"; }

    @Override
    public String getRole() { return "Patient"; }

    @Override
    public String toString() {
        return super.toString() + " | Maladie: " + illness + " | Groupe sanguin: " + bloodType;
    }
}
