import java.util.*;
import java.util.stream.Collectors;

public class HospitalManager {

    private final Map<Integer, Patient> patients     = new HashMap<>();
    private final Map<Integer, Doctor>  doctors      = new HashMap<>();
    private final List<Appointment>     appointments = new ArrayList<>();

    private final String hospitalName;

    public HospitalManager(String hospitalName) {
        this.hospitalName = hospitalName;
    }


    public void addPatient(Patient patient) throws DuplicateIdException {
        if (!patient.isValid())
            throw new IllegalArgumentException("Donnees patient invalides.");
        if (patients.containsKey(patient.getId()))
            throw new DuplicateIdException("Patient", patient.getId());
        patients.put(patient.getId(), patient);
        Patient.incrementCounter();
        Person.incrementCounter();
        System.out.println("Patient ajoute : " + patient.getName());
    }

    public void addDoctor(Doctor doctor) throws DuplicateIdException {
        if (!doctor.isValid())
            throw new IllegalArgumentException("Donnees docteur invalides.");
        if (doctors.containsKey(doctor.getId()))
            throw new DuplicateIdException("Docteur", doctor.getId());
        doctors.put(doctor.getId(), doctor);
        Doctor.incrementCounter();
        Person.incrementCounter();
        System.out.println("Docteur ajoute : " + doctor.getName());
    }


    public Patient findPatientById(int id) throws PersonNotFoundException {
        Patient p = patients.get(id);
        if (p == null) throw new PersonNotFoundException("Patient", id);
        return p;
    }

    public Doctor findDoctorById(int id) throws PersonNotFoundException {
        Doctor d = doctors.get(id);
        if (d == null) throw new PersonNotFoundException("Docteur", id);
        return d;
    }

    public List<Patient> findPatientsByName(String name) {
        return patients.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Doctor> findDoctorsBySpecialty(Doctor.Specialty specialty) {
        return doctors.values().stream()
                .filter(d -> d.getSpecialty() == specialty)
                .collect(Collectors.toList());
    }


    public Appointment scheduleAppointment(int patientId, int doctorId, String date)
            throws PersonNotFoundException {
        Patient patient = findPatientById(patientId);
        Doctor doctor   = findDoctorById(doctorId);
        Appointment appt = new Appointment(patient, doctor, date);
        appointments.add(appt);
        System.out.println(" Rendez-vous planifie : " + appt);
        return appt;
    }

    public void cancelAppointment(int appointmentId) {
        appointments.stream()
                .filter(a -> a.getAppointmentId() == appointmentId)
                .findFirst()
                .ifPresentOrElse(
                    a -> { a.cancel(); System.out.println("Rendez-vous #" + appointmentId + " annule."); },
                    ()  -> System.out.println("Rendez-vous #" + appointmentId + " introuvable.")
                );
    }


    public void displayPatients() {
        System.out.println("\n─── Patients (" + patients.size() + ") ───");
        if (patients.isEmpty()) { System.out.println(" Aucun patient enregistre."); return; }
        patients.values().forEach(System.out::println);
    }

    public void displayDoctors() {
        System.out.println("\n─── Docteurs (" + doctors.size() + ") ───");
        if (doctors.isEmpty()) { System.out.println(" Aucun docteur enregistre."); return; }
        doctors.values().forEach(System.out::println);
    }

    public void displayAppointments() {
        System.out.println("\n─── Rendez-vous (" + appointments.size() + ") ───");
        if (appointments.isEmpty()) { System.out.println(" Aucun rendez-vous planifie."); return; }
        appointments.forEach(System.out::println);
    }

    public void displayStatistics() {
        System.out.println("\n─── Statistiques de " + hospitalName + " ───");
        System.out.println("  Total patients    : " + patients.size());
        System.out.println("  Total docteurs    : " + doctors.size());
        System.out.println("  Total RDV         : " + appointments.size());
        long confirmed = appointments.stream()
                .filter(a -> a.getStatus() == Appointment.Status.CONFIRME).count();
        System.out.println(" RDV confirmes     : " + confirmed);
    }

    public String getHospitalName() { return hospitalName; }
}
