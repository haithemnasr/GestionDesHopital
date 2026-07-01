import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalManager hospital = new HospitalManager("Hopital Central");

        try {
            hospital.addDoctor(new Doctor(1, "Dr. Smith",  45, Doctor.Specialty.CARDIOLOGIE));
            hospital.addDoctor(new Doctor(2, "Dr. Brown",  39, Doctor.Specialty.NEUROLOGIE));
            hospital.addDoctor(new Doctor(3, "Dr. Martin", 52, Doctor.Specialty.PEDIATRIE));
        } catch (DuplicateIdException e) {
            System.out.println("Erreur d'initialisation : " + e.getMessage());
        }

        System.out.println("=== " + hospital.getHospitalName() + " ===");

        while (true) {
            printMenu();
            System.out.print("Votre choix : ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" Veuillez entrer un nombre valide.");
                continue;
            }

            try {
                switch (choice) {

                    case 1:
                        System.out.print("ID patient     : "); int pid   = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Nom            : "); String pn = sc.nextLine();
                        System.out.print("Age            : "); int pa    = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Maladie        : "); String ill = sc.nextLine();
                        System.out.print("Groupe sanguin : "); String bt  = sc.nextLine();
                        hospital.addPatient(new Patient(pid, pn, pa, ill, bt));
                        break;

                    case 2:
                        hospital.displayPatients();
                        break;

                    case 3:
                        hospital.displayDoctors();
                        break;

                    case 4:
                        System.out.print("ID patient  : "); int appPid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("ID docteur  : "); int docId  = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Date (JJ/MM/AAAA) : "); String date = sc.nextLine();
                        Appointment appt = hospital.scheduleAppointment(appPid, docId, date);
                        System.out.print("Confirmer le RDV ? (o/n) : ");
                        if (sc.nextLine().trim().equalsIgnoreCase("o")) appt.confirm();
                        break;

                    case 5:
                        hospital.displayAppointments();
                        break;

                    case 6:
                        System.out.print("ID du rendez-vous : ");
                        hospital.cancelAppointment(Integer.parseInt(sc.nextLine().trim()));
                        break;

                    case 7:
                        System.out.print("Nom a rechercher : ");
                        List<Patient> found = hospital.findPatientsByName(sc.nextLine());
                        if (found.isEmpty()) System.out.println("Aucun resultat.");
                        else found.forEach(System.out::println);
                        break;

                    case 8:
                        System.out.println("Specialites : CARDIOLOGIE, NEUROLOGIE, PEDIATRIE, CHIRURGIE, GENERALE");
                        System.out.print("Specialite : ");
                        try {
                            Doctor.Specialty sp = Doctor.Specialty.valueOf(sc.nextLine().trim().toUpperCase());
                            hospital.findDoctorsBySpecialty(sp).forEach(System.out::println);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Specialite invalide.");
                        }
                        break;

                    case 9:
                        hospital.displayStatistics();
                        // Demonstration de l'attribut static
                        System.out.println("  Total personnes creees (static) : " + Person.getTotalPersons());
                        break;

                    case 0:
                        System.out.println("Au revoir !");
                        sc.close();
                        return;

                    default:
                        System.out.println(" Option invalide.");
                }

            } catch (PersonNotFoundException e) {
                System.out.println(" Introuvable : " + e.getMessage());
            } catch (DuplicateIdException e) {
                System.out.println(" Doublon : " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println(" Numero invalide.");
            } catch (Exception e) {
                System.out.println(" Erreur inattendue : " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n==============================");
        System.out.println("   SYSTEME DE GESTION HOPITAL   ");
        System.out.println("================================");
        System.out.println(" 1. Ajouter un patient         ");
        System.out.println(" 2. Voir les patients          ");
        System.out.println(" 3. Voir les docteurs          ");
        System.out.println(" 4. Planifier un rendez-vous   ");
        System.out.println(" 5. Voir les rendez-vous       ");
        System.out.println(" 6. Annuler un rendez-vous     ");
        System.out.println(" 7. Rechercher un patient      ");
        System.out.println(" 8. Chercher par specialite    ");
        System.out.println(" 9. Statistiques               ");
        System.out.println(" 0. Quitter                    ");
        System.out.println("================================");
    }
}
