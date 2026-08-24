/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.medicarehospital;

/**
 *
 * @author unknown
 */
import java.util.*; 

// ENUM 


enum PatientCategory { 

    INPATIENT, 
    OUTPATIENT, 
    EMERGENCY 

} 

// SUPERCLASS 

class Patient { 

    // Encapsulation 

    private String patientID; 
    private String firstName; 
    private String lastName; 
    private int age; 
    private String gender; 
    private String medicalCondition; 
    private PatientCategory category; 
    public Patient(String patientID, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory category) { 

        this.patientID = patientID; 
        this.firstName = firstName; 
        this.lastName = lastName; 
        this.age = age; 
        this.gender = gender; 
        this.medicalCondition = medicalCondition; 
        this.category = category; 

    } 

    // Getters and Setters 

    public String getPatientID() { 
        return patientID; 

    } 

    public String getFirstName() { 
        return firstName; 

    } 

    public String getLastName() { 
        return lastName; 

    } 
    public int getAge() { 
        return age; 

    } 

    public String getGender() { 
        return gender; 
    } 

    public String getMedicalCondition() { 
        return medicalCondition; 
    } 

    public void setMedicalCondition(String medicalCondition) { 
        this.medicalCondition = medicalCondition; 
    } 

    public PatientCategory getCategory() { 
        return category; 
    } 
    // Base display method 

    public void displayDetails() { 
        System.out.printf("%-8s | %-20s | %-3d | %-10s | %-20s | %-12s | %s%n", patientID,firstName + " " + lastName,age,gender,medicalCondition,category,"N/A"); 
    } 
} 
// SUBCLASS - INHERITANCE + METHOD OVERRIDING 

class Inpatient extends Patient { 

    private int wardNumber; 
    private int bedNumber; 

    // Constructor chaining with super() 

    public Inpatient(String patientID, String firstName, String lastName, int age,String gender, String medicalCondition, int wardNumber, int bedNumber) { 
        super(patientID, firstName, lastName, age, gender,medicalCondition, PatientCategory.INPATIENT); 
        this.wardNumber = wardNumber; 
        this.bedNumber = bedNumber; 

    } 
 
    public int getBedNumber() { 
        return bedNumber; 

    } 

    public void setBedNumber(int bedNumber) { 
        this.bedNumber = bedNumber; 

    } 

    public int getWardNumber() { 
        return wardNumber; 

    } 
    // Method Overriding 

    @Override 

    public void displayDetails() { 

        System.out.printf("%-8s | %-20s | %-3d | %-10s | %-20s | %-12s | B%02d%n",getPatientID(),getFirstName() + " " + getLastName(), getAge(),getGender(),getMedicalCondition(),getCategory(),bedNumber ); 
        System.out.printf(" -> Ward: %d | Bed: B%02d%n",wardNumber,bedNumber); 

    } 
} 

// MAIN SYSTEM CLASS 

public class MediCareHospital { 

    private static final int TOTAL_BEDS = 20; 
    private static final int ROWS = 4; 
    private static final int COLS = 5; 
    private ArrayList<Patient> patients = new ArrayList<>(); 
    private String[][] wardBeds = new String[ROWS][COLS]; 
    private Scanner sc = new Scanner(System.in); 

    public static void main(String[] args) { 
        MediCareHospital hospital = new MediCareHospital(); 
        hospital.runMenu(); 

    } 

    // Constructor 

    public MediCareHospital() { 

        // Initialize all beds to null = Available 

        for (int i = 0; i < ROWS; i++) { 

            for (int j = 0; j < COLS; j++) { 

                wardBeds[i][j] = null; 

            } 
        } 
    } 
    // MENU 
    public void runMenu() { 
        int choice; 
        do { 
            System.out.println(); 
            System.out.println("=============================================="); 
            System.out.println("       MediCare Hospital Management System"); 
            System.out.println("=============================================="); 
            System.out.println("1. Register Patient"); 
            System.out.println("2. Search Patient"); 
            System.out.println("3. Update Patient"); 
            System.out.println("4. Delete Patient"); 
            System.out.println("5. Allocate Bed"); 
            System.out.println("6. Release Bed"); 
            System.out.println("7. Display Ward Layout"); 
            System.out.println("8. Display Reports"); 
            System.out.println("9. Display All Patients - Sorted"); 
            System.out.println("0. Exit"); 
            System.out.println("=============================================="); 
            System.out.print("Enter choice: "); 

            try { 
                choice = sc.nextInt(); 
                sc.nextLine(); 

                switch (choice) { 
                    case 1: 
                        registerPatient(); 
                        break; 

                    case 2: 
                        searchPatient(); 
                        break; 

                    case 3: 
                        updatePatient(); 
                        break; 

                    case 4: 
                        deletePatient(); 
                        break; 
                        
                    case 5: 
                        allocateBed(); 
                        break; 

                    case 6: 
                        releaseBed(); 
                        break; 

                    case 7: 
                        displayWardLayout(); 
                        break; 

                    case 8: 
                        displayReports(); 
                        break; 

                    case 9: 
                        displayAllPatientsSorted(); 
                        break; 

                    case 0: 
                        System.out.println("Exiting MediCare Hospital System..."); 
                        break; 
                    default: 
                        System.out.println("Invalid choice! Please enter 0-9."); 

                } 

            } catch (InputMismatchException e) { 
                System.out.println("Invalid input! Please enter a number."); 
                sc.nextLine(); 
                choice = -1; 
            } 
        } while (choice != 0); 
    } 
    // FEATURE 1: REGISTER PATIENT 

    public void registerPatient() { 
        
        System.out.println(); 
        System.out.println("--- REGISTER PATIENT ---"); 
        System.out.print("Enter Patient ID: "); 
        String id = sc.nextLine(); 

        if (searchPatientByID(id) != null) { 
            System.out.println("Error: Patient ID already exists!"); 
            return;

        } 

        System.out.print("First Name: "); 
        String fn = sc.nextLine(); 
        System.out.print("Last Name: "); 
        String ln = sc.nextLine(); 

        int age; 

        while (true) { 
            System.out.print("Age: "); 

            try { 
                age = sc.nextInt(); 
                sc.nextLine(); 
 
                if (age < 0) { 
                    System.out.println("Age cannot be negative."); 
                } else { 
                    break; 

                } 

            } catch (InputMismatchException e) { 
                System.out.println("Please enter a valid age."); 
                sc.nextLine(); 
            } 
        } 

        System.out.print("Gender M/F/O: "); 
        String gender = sc.nextLine(); 
        System.out.print("Medical Condition: "); 
        String condition = sc.nextLine(); 
        PatientCategory cat; 

        while (true) { 

            System.out.print("Category [INPATIENT/OUTPATIENT/EMERGENCY]: " ); 
            String categoryInput = sc.nextLine().toUpperCase(); 
            try { 
                cat = PatientCategory.valueOf(categoryInput); 
                break; 

            } catch (IllegalArgumentException e) { 
                System.out.println("Invalid category. Please enter INPATIENT, OUTPATIENT or EMERGENCY."); 

            } 
        } 
        // INPATIENT 

        if (cat == PatientCategory.INPATIENT) { 

            if (isWardFull()) { 
                System.out.println("Ward is FULL. Cannot admit inpatient."); 
                return; 
            } 

            int bedNum = allocateFirstAvailableBed(id); 

            if (bedNum == -1) { 
                System.out.println("No beds available."); 
                return; 

            } 
            
            Inpatient inpatient = new Inpatient(id,fn,ln,age,gender,condition,1,bedNum);  
            patients.add(inpatient); 
            System.out.println(); 
            System.out.println("Patient registered successfully!"); 
            System.out.println("Inpatient registered and allocated Bed B"+ String.format("%02d", bedNum)); 

        } else { 

            // OUTPATIENT or EMERGENCY 

            patients.add(new Patient(id,fn,ln,age,gender,condition,cat)); 
            System.out.println(); 
            System.out.println("Patient registered successfully!"); 
        } 
    } 

    // SEARCH PATIENT BY ID 

    public Patient searchPatientByID(String id) { 
        for (Patient p : patients) { 
            if (p.getPatientID().equalsIgnoreCase(id)) { 
                return p; 

            } 
        } 

        return null; 

    } 

    // SEARCH PATIENT 

    public void searchPatient() { 

        System.out.println(); 
        System.out.println("--- SEARCH PATIENT ---"); 
        System.out.print("Enter Patient ID to search: "); 
        String id = sc.nextLine(); 
        Patient p = searchPatientByID(id); 

        if (p != null) { 
            System.out.println(); 
            System.out.println( "ID  | Name | Age | Gender| Condition | Category| Bed" ); 
            System.out.println("---------------------------------------------------------------------------------------------------"); 
            p.displayDetails(); 

        } else { 

            System.out.println("Patient not found."); 
        } 
    } 

    // UPDATE PATIENT 

    public void updatePatient() { 

        System.out.println(); 
        System.out.println("--- UPDATE PATIENT ---"); 
        System.out.print("Enter Patient ID to update: "); 
        Patient p = searchPatientByID(sc.nextLine()); 

        if (p == null) { 

            System.out.println("Patient not found."); 
            return; 
        } 

        System.out.print("New Medical Condition: ");  
        String condition = sc.nextLine(); 
        p.setMedicalCondition(condition); 
        System.out.println("Patient updated successfully."); 

    } 

    // DELETE PATIENT 

    public void deletePatient() { 

        System.out.println(); 
        System.out.println("--- DELETE PATIENT ---"); 
        System.out.print("Enter Patient ID to delete: "); 
        Patient p = searchPatientByID(sc.nextLine()); 

        if (p == null) { 

            System.out.println("Patient not found."); 
            return; 

        } 

        if (p instanceof Inpatient) { 
            releaseBedByID(p.getPatientID()); 

        } 
        patients.remove(p); 
        System.out.println("Patient deleted successfully."); 

    } 

    // FEATURE 2: BED MANAGEMENT 

    // Allocate first available bed 

    private int allocateFirstAvailableBed(String patientID) { 
        for (int i = 0; i < ROWS; i++) { 
            for (int j = 0; j < COLS; j++) { 

                if (wardBeds[i][j] == null) { 
                    wardBeds[i][j] = patientID; 
                    return (i * COLS) + j + 1; 

                } 
            } 
        } 

        return -1; 

    } 
    // MANUALLY ALLOCATE BED 

    public void allocateBed() { 

        System.out.println(); 
        System.out.println("--- ALLOCATE BED ---"); 
        System.out.print("Enter Inpatient ID to allocate bed: "); 
        String id = sc.nextLine(); 
        Patient p = searchPatientByID(id); 

        if (p == null) { 
            System.out.println("Patient not found."); 
            return; 
        }  

        if (p.getCategory() != PatientCategory.INPATIENT) { 
            System.out.println("Only Inpatients can be allocated a bed."); 
            return; 
        } 
        Inpatient inpatient = (Inpatient) p; 

        // Check if patient already has a bed 

        if (hasBed(id)) { 
            System.out.println("This patient already has a bed allocated."); 
            return; 
        } 

        if (isWardFull()) { 
            System.out.println("Ward is FULL."); 
            return; 
        } 
        int bed = allocateFirstAvailableBed(id); 
        if (bed == -1) { 
            System.out.println("No beds available."); 
            return; 

        } 
        inpatient.setBedNumber(bed); 
        System.out.println("Bed B" + String.format("%02d", bed)+ " allocated successfully."); 

    } 
    // RELEASE BED 

    public void releaseBed() { 
        System.out.println(); 
        System.out.println("--- RELEASE BED ---"); 
        System.out.print("Enter Inpatient ID to discharge: "); 
        String id = sc.nextLine(); 
        releaseBedByID(id); 

    }  

    // RELEASE BED BY PATIENT ID 

    private void releaseBedByID(String id) { 

        boolean found = false; 
        
        for (int i = 0; i < ROWS; i++) { 

            for (int j = 0; j < COLS; j++) { 
 
                if (id.equals(wardBeds[i][j])) { 

                    wardBeds[i][j] = null; 

                    Patient p = searchPatientByID(id); 

                    if (p instanceof Inpatient) { 
                        ((Inpatient) p).setBedNumber(0); 

                    }  
                    System.out.println("Bed released successfully."); 
                    found = true; 
                    return; 
                } 
            } 
        } 
        if (!found) { 
            System.out.println("No bed was allocated to this patient."); 

        } 

    } 
    // CHECK IF PATIENT HAS A BED 

    private boolean hasBed(String patientID) { 

        for (int i = 0; i < ROWS; i++) { 
            for (int j = 0; j < COLS; j++) { 
                if (patientID.equals(wardBeds[i][j])) { 
                    return true; 
                } 
            } 
        } 
        return false; 

    } 

    // DISPLAY WARD LAYOUT 

    public void displayWardLayout() { 

        System.out.println(); 
        System.out.println("--- WARD LAYOUT 4x5 ---"); 

        int bedNum = 1; 

        for (int i = 0; i < ROWS; i++) { 

            for (int j = 0; j < COLS; j++) { 

                String status;  
                if (wardBeds[i][j] == null) { 
                    status = "Available"; 

                } else { 
                    status = "Occupied"; 
                } 
                System.out.printf("B%02d[%s]\t", bedNum++,status); 
            } 
            System.out.println(); 
        } 
    } 

    // CHECK IF WARD IS FULL 

    private boolean isWardFull() { 
        return getOccupiedBedCount() >= TOTAL_BEDS; 

    } 

    // FEATURE 3: REPORTS 

    public void displayReports() { 

        System.out.println(); 
        System.out.println("--- PATIENT REPORT ---"); 
        System.out.printf("%-8s | %-20s | %-3s | %-10s | %-20s | %-12s | %s%n","ID","Name","Age","Gender","Condition","Category","Bed"); 
        System.out.println("-----------------------------------------------------------------------------------------------------" ); 

        for (Patient p : patients) { 

            p.displayDetails(); 

        } 

        System.out.println(); 
        System.out.println("--- BED REPORT ---"); 
        displayAvailableBeds(); 
        displayOccupiedBeds(); 
        int occupied = getOccupiedBedCount(); 
        double percent = (occupied / (double) TOTAL_BEDS) * 100; 
        System.out.printf("%nTotal Beds: %d | Occupied: %d | Available: %d | Occupancy: %.1f%%%n",TOTAL_BEDS,occupied,TOTAL_BEDS - occupied,percent); 

    } 

    // DISPLAY ALL PATIENTS SORTED 

    public void displayAllPatientsSorted() { 
        System.out.println(); 
        System.out.println("--- ALL PATIENTS SORTED BY SURNAME ---"); 

        if (patients.isEmpty()) { 
            System.out.println("No patients registered."); 
            return; 
        }
     
        Collections.sort(patients, new Comparator<Patient>() { 
    @Override 
    public int compare(Patient p1, Patient p2) { 
        return p1.getLastName().compareToIgnoreCase(p2.getLastName()); 
    } 
}); 
     
        System.out.printf("%-8s | %-20s | %-3s | %-10s | %-20s | %-12s | %s%n","ID","Name","Age","Gender","Condition","Category","Bed"  ); 
        System.out.println( "-----------------------------------------------------------------------------------------------------"); 

        for (Patient p : patients) { 
            p.displayDetails(); 
        } 
    } 
    // DISPLAY AVAILABLE BEDS 

    private void displayAvailableBeds() { 

        System.out.print("Available Beds: "); 
        boolean found = false; 
        for (int i = 0; i < ROWS; i++) { 
            for (int j = 0; j < COLS; j++) { 

                if (wardBeds[i][j] == null) { 
                  System.out.print("B"+ String.format("%02d", i * COLS + j + 1  ) + " " ); 
                    found = true; 

                } 
            } 
        } 

        if (!found) {  
            System.out.print("None"); 
        } 
        System.out.println(); 

    } 

    // DISPLAY OCCUPIED BEDS 

    private void displayOccupiedBeds() { 
        System.out.print("Occupied Beds: "); 
        boolean found = false; 

        for (int i = 0; i < ROWS; i++) { 
            for (int j = 0; j < COLS; j++) { 
                if (wardBeds[i][j] != null) { 
                    System.out.print("B"+ String.format( "%02d", i * COLS + j + 1) + "=" + wardBeds[i][j] + " "); 
                    found = true; 

                } 
            } 
        } 

        if (!found) { 
            System.out.print("None"); 
        } 
        System.out.println(); 
    } 

    // COUNT OCCUPIED BEDS 

    private int getOccupiedBedCount() { 
        int count = 0; 
        for (String[] row : wardBeds) { 
            for (String bed : row) { 
                if (bed != null) { 
                    count++; 
                } 
            } 
        } 
        return count; 
    } 
} 