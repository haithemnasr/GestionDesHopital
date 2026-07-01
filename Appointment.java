public class Appointment {

    public enum Status {
        EN_ATTENTE, CONFIRME, ANNULE, TERMINE
    }

    private static int counter = 0;
    private final int appointmentId;

    private Patient patient;
    private Doctor doctor;
    private String date;
    private Status status;
    private String notes;

    public Appointment(Patient patient, Doctor doctor, String date) {
        this.appointmentId = ++counter;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.status = Status.EN_ATTENTE;
        this.notes = "";
    }

    public int getAppointmentId()    { return appointmentId; }
    public Patient getPatient()      { return patient; }
    public Doctor getDoctor()        { return doctor; }
    public String getDate()          { return date; }
    public Status getStatus()        { return status; }
    public String getNotes()         { return notes; }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void addNote(String note) {
        this.notes = note;
    }

    public void confirm()  { this.status = Status.CONFIRME; }
    public void cancel()   { this.status = Status.ANNULE; }
    public void complete() { this.status = Status.TERMINE; }

    @Override
    public String toString() {
        return "Rendez-vous #" + appointmentId +
               " | Patient: " + patient.getName() +
               " | Docteur: " + doctor.getName() +
               " | Date: " + date +
               " | Statut: " + status;
    }
}
