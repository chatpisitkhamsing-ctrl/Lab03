// 680610743 Chatpisit Khamsing
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, AB, O)
    private String phoneNumber; // patient's contact phone number

    // Default fallback values when invalid input is provided
    private static final int DEFAULT_ID = 0;
    private static final String DEFAULT_NAME = "Unknown";
    private static final int MIN_BIRTH_YEAR = 1900;
    private static final int MAX_BIRTH_YEAR = 2026;
    private static final int DEFAULT_BIRTH_YEAR = 1900;
    private static final double MIN_HEIGHT = 30.0;
    private static final double MAX_HEIGHT = 300.0;
    private static final double DEFAULT_HEIGHT = 170.0;
    private static final double MIN_WEIGHT = 0.5;
    private static final double MAX_WEIGHT = 500.0;
    private static final double DEFAULT_WEIGHT = 65.0;
    private static final String DEFAULT_BLOOD_GROUP = "Unknown";
    private static final String DEFAULT_PHONE_NUMBER = "N/A";

    // Overloaded constructor using constructor chaining with default bloodGroup and phoneNumber
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, DEFAULT_BLOOD_GROUP, DEFAULT_PHONE_NUMBER);
    }

    // Primary constructor with validation and fallback to default values
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        // Validate ID
        this.id = (id >= 0) ? id : DEFAULT_ID;

        // Validate name
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            this.name = DEFAULT_NAME;
        }

        // Validate birthYear
        if (birthYear >= MIN_BIRTH_YEAR && birthYear <= MAX_BIRTH_YEAR) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = DEFAULT_BIRTH_YEAR;
        }

        // Validate height (cm)
        if (height >= MIN_HEIGHT && height <= MAX_HEIGHT) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        // Validate weight (kg)
        if (weight >= MIN_WEIGHT && weight <= MAX_WEIGHT) {
            this.weight = weight;
        } else {
            this.weight = DEFAULT_WEIGHT;
        }

        // Validate bloodGroup
        if (bloodGroup != null) {
            String normalizedGroup = bloodGroup.trim().toUpperCase();
            if (normalizedGroup.equals("A") || normalizedGroup.equals("B") ||
                    normalizedGroup.equals("AB") || normalizedGroup.equals("O")) {
                this.bloodGroup = normalizedGroup;
            } else {
                this.bloodGroup = DEFAULT_BLOOD_GROUP;
            }
        } else {
            this.bloodGroup = DEFAULT_BLOOD_GROUP;
        }

        // Validate phoneNumber
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber.trim();
        } else {
            this.phoneNumber = DEFAULT_PHONE_NUMBER;
        }
    }

    // Getter methods
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    // Calculate age from birthYear; returns -1 if currentYear is earlier than birthYear
    public int getAge(int currentYear) {
        if (currentYear < this.birthYear) {
            return -1;
        }
        return currentYear - this.birthYear;
    }

    // Calculate BMI: weight (kg) / (height (m))^2
    public double getBMI() {
        if (this.height <= 0 || this.weight <= 0) {
            return 0.0;
        }
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    // Return formatted patient details as a String
    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber + "\n" +
                String.format("Patient BMI: %.2f", getBMI());
    }
}
