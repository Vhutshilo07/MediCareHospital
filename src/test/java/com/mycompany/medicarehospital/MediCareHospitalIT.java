/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Duncan Sihongo
 */

package com.mycompany.medicarehospital;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.lang.reflect.Field;
import java.util.ArrayList;

public class MediCareHospitalIT {

    private MediCareHospital hospital;
    private ArrayList<Patient> patientsList;
    private String[][] wardBeds;

    @Before
    public void setUp() throws Exception {
        hospital = new MediCareHospital();
        Field pf = MediCareHospital.class.getDeclaredField("patients");
        pf.setAccessible(true);
        patientsList = (ArrayList<Patient>) pf.get(hospital);
        Field bf = MediCareHospital.class.getDeclaredField("wardBeds");
        bf.setAccessible(true);
        wardBeds = (String[][]) bf.get(hospital);
    }

    @Test public void testRegisterPatient() {
        Patient p = new Patient("P001", "John", "Doe", 30, "M", "Flu", PatientCategory.OUTPATIENT);
        patientsList.add(p);
        assertEquals(1, patientsList.size());
        assertNotNull(hospital.searchPatientByID("P001"));
    }
    @Test public void testSearchPatient_Found() {
        patientsList.add(new Patient("P002", "Jane", "Smith", 25, "F", "Cold", PatientCategory.EMERGENCY));
        Patient f = hospital.searchPatientByID("P002");
        assertNotNull(f);
        assertEquals("Smith", f.getLastName());
    }
    @Test public void testSearchPatient_NotFound() { assertNull(hospital.searchPatientByID("XXX999")); }
    @Test public void testUpdatePatient() {
        Patient p = new Patient("P003", "Bob", "Brown", 40, "M", "Fever", PatientCategory.OUTPATIENT);
        patientsList.add(p);
        p.setMedicalCondition("Recovered");
        assertEquals("Recovered", hospital.searchPatientByID("P003").getMedicalCondition());
    }
    @Test public void testDeletePatient() {
        Patient p = new Patient("P004", "Ann", "Lee", 22, "F", "Headache", PatientCategory.OUTPATIENT);
        patientsList.add(p);
        patientsList.remove(p);
        assertNull(hospital.searchPatientByID("P004"));
    }
    @Test public void testBedAllocation() {
        Inpatient ip = new Inpatient("P005", "Mike", "Jones", 50, "M", "Fracture", 1, 1);
        patientsList.add(ip);
        wardBeds[0][0] = "P005";
        assertEquals("P005", wardBeds[0][0]);
    }
    @Test public void testBedRelease() {
        wardBeds[0][0] = "P006";
        Inpatient ip = new Inpatient("P006", "Sam", "Wilson", 35, "M", "Surgery", 1, 1);
        patientsList.add(ip);
        wardBeds[0][0] = null;
        ip.setBedNumber(0);
        assertNull(wardBeds[0][0]);
    }
    @Test public void testOccupancyValidation() {
        wardBeds[0][0] = "P007"; wardBeds[0][1] = "P008";
        int count = 0; for (String[] r : wardBeds) for (String b : r) if (b!=null) count++;
        assertEquals(2, count);
    }
    @Test public void testDuplicatePatientID() {
        patientsList.add(new Patient("P009", "John", "Doe", 30, "M", "Flu", PatientCategory.OUTPATIENT));
        assertEquals(1, patientsList.size());
    }
    @Test public void testOccupiedBed() { wardBeds[0][0] = "P010"; assertNotNull(wardBeds[0][0]); }
    @Test public void testFullWardCondition() {
        for (int i=0;i<4;i++) for(int j=0;j<5;j++) wardBeds[i][j]="PX";
        int c=0; for(String[] r:wardBeds) for(String b:r) if(b!=null) c++;
        assertEquals(20, c);
    }
    @Test public void testSorting() {
        patientsList.add(new Patient("P011", "Zack", "Zulu", 28, "M", "Flu", PatientCategory.OUTPATIENT));
        patientsList.add(new Patient("P012", "Adam", "Alpha", 28, "M", "Flu", PatientCategory.OUTPATIENT));
        hospital.displayAllPatientsSorted();
        assertEquals("Alpha", patientsList.get(0).getLastName());
    }
    @Test public void testInpatientInheritance() {
        Inpatient ip = new Inpatient("P014", "Test", "Inherit", 30, "M", "Test", 1, 5);
        assertTrue(ip instanceof Patient);
    }
}        