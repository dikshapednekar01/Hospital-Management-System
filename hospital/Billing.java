
package hospital;

public class Billing {

    private int appointmentId;
    private double consultationFee;
    private double medicineCharges;
    private double totalAmount;

    public Billing(int appointmentId, double consultationFee,
                   double medicineCharges) {

        this.appointmentId = appointmentId;
        this.consultationFee = consultationFee;
        this.medicineCharges = medicineCharges;

        this.totalAmount = consultationFee + medicineCharges;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getMedicineCharges() {
        return medicineCharges;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
