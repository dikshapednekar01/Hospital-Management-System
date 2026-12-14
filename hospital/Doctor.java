
package hospital;

public class Doctor {

    private int doctorId;
    private String name;
    private String specialization;
    private String phone;
    private double consultationFee;

    // Constructor
    public Doctor(String name, String specialization,
                  String phone, double consultationFee) {

        this.name = name;
        this.specialization = specialization;
        this.phone = phone;
        this.consultationFee = consultationFee;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getPhone() {
        return phone;
    }

    public double getConsultationFee() {
        return consultationFee;
    }
}
