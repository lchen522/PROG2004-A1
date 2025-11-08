public class Appointment {
    private String patientName;
    private String patientMobile;
    private String timeSlot;
    private HealthProfessional selectedProfessional;

    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "N/A";
        this.timeSlot = "N/A";
        this.selectedProfessional = new HealthProfessional();
    }

    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional selectedProfessional) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.selectedProfessional = selectedProfessional;
    }

    public void printAppointmentDetails() {
        System.out.println("📅 Appointment Details:");
        System.out.println("  Patient: " + patientName);
        System.out.println("  Mobile: " + patientMobile);
        System.out.println("  Time: " + timeSlot);
        System.out.println("  With:");
        selectedProfessional.printDetails();
        System.out.println();
    }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getPatientMobile() { return patientMobile; }
    public void setPatientMobile(String patientMobile) { this.patientMobile = patientMobile; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public HealthProfessional getSelectedProfessional() { return selectedProfessional; }
    public void setSelectedProfessional(HealthProfessional selectedProfessional) { this.selectedProfessional = selectedProfessional; }
}
