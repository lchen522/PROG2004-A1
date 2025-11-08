import java.util.ArrayList;
import java.util.Iterator;

public class AssignmentOne {
    // Part 5: 全局appointments列表 - 添加final修饰符
    private static final ArrayList<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("// Part 3 – Using classes and objects");

        // 创建三个全科医生对象
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Alice Smith", "Family Medicine", true);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Bob Johnson", "Primary Care", false);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Charlie Lee", "Community Health", true);

        // 创建两个外科医生对象
        Surgeon surgeon1 = new Surgeon(201, "Dr. David Wilson", "Surgery", "Cardiothoracic");
        Surgeon surgeon2 = new Surgeon(202, "Dr. Eva Brown", "Surgery", "Orthopedics");

        // 打印所有健康专业人员
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        surgeon1.printDetails();
        surgeon2.printDetails();

        System.out.println("---");

        // Part 5 – Collection of appointments
        System.out.println("// Part 5 – Collection of appointments");

        // 创建预约
        createAppointment("John Smith", "0411222333", "09:00", gp1);
        createAppointment("Sarah Chen", "0411444555", "10:30", gp2);
        createAppointment("Mike Wilson", "0411666777", "14:00", surgeon1);
        createAppointment("Lisa Brown", "0411888999", "15:30", surgeon2);

        // 打印所有预约
        System.out.println("\nAll appointments:");
        printExistingAppointments();

        // 取消一个预约
        System.out.println("\nCancelling appointment for 0411666777:");
        cancelBooking("0411666777");

        // 再次打印
        System.out.println("\nRemaining appointments after cancellation:");
        printExistingAppointments();

        System.out.println("---");
    }

    // 创建预约方法
    public static void createAppointment(String patientName, String patientMobile, String timeSlot, HealthProfessional professional) {
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                timeSlot == null || timeSlot.trim().isEmpty() ||
                professional == null) {
            System.out.println("❌ Error: All appointment details are required!");
            return;
        }

        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, professional);
        appointments.add(newAppointment);
        System.out.println("✅ Appointment created for " + patientName + " at " + timeSlot);
    }

    // 打印预约方法
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }

        for (Appointment appointment : appointments) {
            appointment.printAppointmentDetails();
        }
    }

    // 取消预约方法
    public static void cancelBooking(String patientMobile) {
        Iterator<Appointment> iterator = appointments.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Appointment appointment = iterator.next();
            if (appointment.getPatientMobile().equals(patientMobile)) {
                iterator.remove();
                System.out.println("✅ Appointment cancelled for mobile: " + patientMobile);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ No appointment found for mobile: " + patientMobile);
        }
    }
}