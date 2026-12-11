public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test 7-argument constructor with valid data
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println("--------------------");

        // Test 5-argument constructor (constructor chaining)
        Patient basicPatient = new Patient(1002, "Jane Smith", 1995, 165.0, 55.0);
        System.out.println("Name: " + basicPatient.getName());
        System.out.println("Blood Group: " + basicPatient.getBloodGroup());
        System.out.println("Phone Number: " + basicPatient.getPhoneNumber());
        System.out.printf("Patient BMI: %.2f%n", basicPatient.getBMI());
        System.out.println("--------------------");

        // Test invalid values (fallback to defaults)
        Patient invalidPatient = new Patient(1003, "", 2050, -160.0, -65.0, "Z", "");
        System.out.println(invalidPatient.getDetails(currentYear));
        System.out.println("--------------------");

        // Test invalid currentYear
        System.out.println("Age with invalid year (1026): " + patient.getAge(1026));
    }
}
