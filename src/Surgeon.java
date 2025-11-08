public class Surgeon extends HealthProfessional {
    private String specialty;
    
    public Surgeon() {
        super();
        this.specialty = "General Surgery";
    }
    
    public Surgeon(int id, String name, String department, String specialty) {
        super(id, name, department);
        this.specialty = specialty;
    }
    
    @Override
    public void printDetails() {
        System.out.println("=== Surgeon ===");
        super.printDetails();
        System.out.println("  Specialty: " + specialty);
        System.out.println("===============");
    }
    
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
}
