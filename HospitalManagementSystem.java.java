import java.util.*;

// Patient Class
class Patient {
    private int patientId;
    private String patientName;
    private int age;

    public Patient(int patientId, String patientName, int age) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
    }

    public String getPatientName() {
        return patientName;
    }
}

// Doctor Class
class Doctor {
    private int doctorId;
    private String doctorName;
    private String specialization;
    private double consultationFee;

    public Doctor(int doctorId, String doctorName,
                  String specialization, double consultationFee) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }
}

// Appointment Class
class Appointment {
    private Patient patient;
    private Doctor doctor;
    private String appointmentDate;
    private double labCharges;

    public Appointment(Patient patient, Doctor doctor,
                       String appointmentDate, double labCharges) {
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.labCharges = labCharges;
    }

    public double calculateBill() {
        return doctor.getConsultationFee() + labCharges;
    }

    public String getPatientName() {
        return patient.getPatientName();
    }

    public String getDoctorName() {
        return doctor.getDoctorName();
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public double getLabCharges() {
        return labCharges;
    }

    public double getTotalBill() {
        return calculateBill();
    }
}

// Hospital Class
class Hospital {
    private String hospitalName;

    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public void displayHospital() {
        System.out.println("\nHospital Name : " + hospitalName);
    }
}

// Main Class
public class HospitalManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hospital Name: ");
        String hospitalName = sc.nextLine();

        Hospital hospital = new Hospital(hospitalName);

        // Predefined Doctors
        ArrayList<Doctor> doctors = new ArrayList<>();

        doctors.add(new Doctor(101, "Dr. Kumar", "Cardiology", 500));
        doctors.add(new Doctor(102, "Dr. Priya", "Dermatology", 400));
        doctors.add(new Doctor(103, "Dr. Ravi", "Neurology", 700));

        // Store appointments
        ArrayList<Appointment> appointments = new ArrayList<>();

        System.out.print("\nEnter Number of Patients: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nPatient " + i);

            System.out.print("Enter Patient ID: ");
            int pid = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String pname = sc.nextLine();

            System.out.print("Enter Patient Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            // Display Doctor List
            System.out.println("\nAvailable Doctors");
            for (int j = 0; j < doctors.size(); j++) {
                System.out.println((j + 1) + ". "
                        + doctors.get(j).getDoctorName()
                        + " (" + doctors.get(j).getSpecialization() + ")");
            }

            System.out.print("Select Doctor: ");
            int choice = sc.nextInt();
            sc.nextLine();

            Doctor selectedDoctor = doctors.get(choice - 1);

            System.out.print("Enter Appointment Date: ");
            String date = sc.nextLine();

            System.out.print("Enter Lab Charges: ");
            double labCharges = sc.nextDouble();
            sc.nextLine();

            Patient patient = new Patient(pid, pname, age);

            Appointment appointment =
                    new Appointment(patient, selectedDoctor,
                            date, labCharges);

            appointments.add(appointment);
        }

        // Display Records
        hospital.displayHospital();

        System.out.println("\n================ PATIENT RECORDS ================");

        System.out.printf("%-15s %-15s %-15s %-15s %-15s\n",
                "Patient Name",
                "Doctor Name",
                "Date",
                "Lab Charges",
                "Total Bill");

        System.out.println("---------------------------------------------------------------------");

        for (Appointment a : appointments) {
            System.out.printf("%-15s %-15s %-15s %-15.2f %-15.2f\n",
                    a.getPatientName(),
                    a.getDoctorName(),
                    a.getAppointmentDate(),
                    a.getLabCharges(),
                    a.getTotalBill());
        }

        sc.close();
    }
}
