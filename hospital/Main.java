
package hospital;

import java.util.Scanner;

public class Main {

    // PATIENT MANAGEMENT
    public static void patientMenu(Scanner sc) {

        PatientDAO dao = new PatientDAO();
        int choice;

        do {
            System.out.println("\n===== PATIENT MANAGEMENT =====");
            System.out.println("1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    Patient p = new Patient(name, age, gender, phone, address);
                    dao.addPatient(p);
                    break;

                case 2:
                    dao.displayPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int pid = Integer.parseInt(sc.nextLine());
                    dao.searchPatient(pid);
                    break;

                case 4:
                    System.out.print("Enter Patient ID to Update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Gender: ");
                    String newGender = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("Enter New Address: ");
                    String newAddress = sc.nextLine();

                    Patient updatedPatient = new Patient(
                            newName, newAge, newGender, newPhone, newAddress);

                    dao.updatePatient(updateId, updatedPatient);
                    break;

                case 5:
                    System.out.print("Enter Patient ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    dao.deletePatient(deleteId);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }


    // DOCTOR MANAGEMENT
    public static void doctorMenu(Scanner sc) {

        DoctorDAO dao = new DoctorDAO();
        int choice;

        do {
            System.out.println("\n===== DOCTOR MANAGEMENT =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. Display Doctors");
            System.out.println("3. Search Doctor");
            System.out.println("4. Update Doctor");
            System.out.println("5. Delete Doctor");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Doctor Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = Double.parseDouble(sc.nextLine());

                    Doctor d = new Doctor(name, specialization, phone, fee);
                    dao.addDoctor(d);
                    break;

                case 2:
                    dao.displayDoctors();
                    break;

                case 3:
                    System.out.print("Enter Doctor Specialization: ");
                    String search = sc.nextLine();
                    dao.searchDoctor(search);
                    break;

                case 4:
                    System.out.print("Enter Doctor ID to Update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Specialization: ");
                    String newSpecialization = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    System.out.print("Enter New Consultation Fee: ");
                    double newFee = Double.parseDouble(sc.nextLine());

                    Doctor updatedDoctor = new Doctor(
                            newName, newSpecialization, newPhone, newFee);

                    dao.updateDoctor(updateId, updatedDoctor);
                    break;

                case 5:
                    System.out.print("Enter Doctor ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    dao.deleteDoctor(deleteId);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }


    // APPOINTMENT MANAGEMENT
    public static void appointmentMenu(Scanner sc) {

        AppointmentDAO dao = new AppointmentDAO();
        int choice;

        do {
            System.out.println("\n===== APPOINTMENT MANAGEMENT =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. Display Appointments");
            System.out.println("3. Search Appointment");
            System.out.println("4. Update Appointment");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int pid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Doctor ID: ");
                    int did = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time (HH:MM:SS): ");
                    String time = sc.nextLine();

                    Appointment a = new Appointment(
                            pid, did, date, time, "Booked");

                    dao.bookAppointment(a);
                    break;

                case 2:
                    dao.displayAppointments();
                    break;

                case 3:
                    System.out.print("Enter Appointment ID: ");
                    int aid = Integer.parseInt(sc.nextLine());
                    dao.searchAppointment(aid);
                    break;

                case 4:
                    System.out.print("Enter Appointment ID to Update: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Patient ID: ");
                    int newPid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Doctor ID: ");
                    int newDid = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Date (YYYY-MM-DD): ");
                    String newDate = sc.nextLine();

                    System.out.print("Enter New Time (HH:MM:SS): ");
                    String newTime = sc.nextLine();

                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    Appointment updatedAppointment = new Appointment(
                            newPid, newDid, newDate, newTime, status);

                    dao.updateAppointment(updateId, updatedAppointment);
                    break;

                case 5:
                    System.out.print("Enter Appointment ID to Cancel: ");
                    int cancelId = Integer.parseInt(sc.nextLine());
                    dao.cancelAppointment(cancelId);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }


    // BILLING MANAGEMENT
    public static void billingMenu(Scanner sc) {

        BillingDAO dao = new BillingDAO();
        int choice;

        do {
            System.out.println("\n===== BILLING MANAGEMENT =====");
            System.out.println("1. Generate Bill");
            System.out.println("2. Display All Bills");
            System.out.println("3. Search Bill");
            System.out.println("4. Back to Main Menu");

            System.out.print("Enter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Appointment ID: ");
                    int appointmentId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Medicine Charges: ");
                    double medicineCharges = Double.parseDouble(sc.nextLine());

                    dao.generateBill(appointmentId, medicineCharges);
                    break;

                case 2:
                    dao.displayBills();
                    break;

                case 3:
                    System.out.print("Enter Bill ID: ");
                    int billId = Integer.parseInt(sc.nextLine());
                    dao.searchBill(billId);
                    break;

                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }


    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Billing Management");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    patientMenu(sc);
                    break;

                case 2:
                    doctorMenu(sc);
                    break;

                case 3:
                    appointmentMenu(sc);
                    break;

                case 4:
                    billingMenu(sc);
                    break;

                case 5:
                    System.out.println("Thank You for Using Hospital Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
