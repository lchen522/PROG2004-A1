public class GeneralPractitioner extends HealthProfessional {
    private boolean canMakeHouseCall;
    
    public GeneralPractitioner() {
        super();
        this.canMakeHouseCall = false;
    }
    
    public GeneralPractitioner(int id, String name, String department, boolean canMakeHouseCall) {
        super(id, name, department);
        this.canMakeHouseCall = canMakeHouseCall;
    }
    
    @Override
    public void printDetails() {
        System.out.println("=== General Practitioner ===");
        super.printDetails();
        System.out.println("  Can Make House Calls: " + (canMakeHouseCall ? "Yes" : "No"));
        System.out.println("============================");
    }
    
    public boolean canMakeHouseCall() { return canMakeHouseCall; }
    public void setCanMakeHouseCall(boolean canMakeHouseCall) { this.canMakeHouseCall = canMakeHouseCall; }
}
