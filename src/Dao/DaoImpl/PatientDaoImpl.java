package Dao.DaoImpl;

import Dao.GenericDao;
import Dao.PatientDao;
import Database.Database;
import Model.Hospital;
import Model.Patient;

import java.util.*;

public class PatientDaoImpl implements PatientDao {
   private Database database;

    public PatientDaoImpl(Database database) {
        this.database = database;
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        for (Hospital hospital : database.getHospitalList()){
            if(hospital.getId().equals(id)){
                hospital.getPatients().addAll(patients);
                return "Patient added successfully";
            }
        }
        throw new IllegalArgumentException("Hospital with " + id + " not found");

    }

    @Override
    public Patient getPatientById(Long id) {
        for (Hospital hospital : database.getHospitalList()){
            for (Patient patient : hospital.getPatients()){
                if (patient.getId().equals(id)) {
                    return patient;
                }
            }
        }
        throw new IllegalArgumentException("Patient with " + id + " not found");
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        Map<Integer, Patient> patientMap = new LinkedHashMap<>();
        for (Hospital hospital: database.getHospitalList()){
            for (Patient patient : hospital.getPatients()){
                patientMap.put(patient.getAge(),patient);
            }
        }
        return patientMap;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> allPatient = new ArrayList<>();
        for (Hospital hospital:database.getHospitalList()){
            allPatient.addAll(hospital.getPatients());
        }
        Comparator<Patient> comparator = Comparator.comparingInt(Patient::getAge);

        if ("desc".equalsIgnoreCase(ascOrDesc)) {
            comparator = comparator.reversed();
        } else if (!"asc".equalsIgnoreCase(ascOrDesc)) {
            throw new IllegalArgumentException("ascOrDesc must be 'asc' or 'desc'");
        }

        allPatient.sort(comparator);

        return allPatient;

    }

    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital hospital:database.getHospitalList()){
            if (hospital.getId().equals(hospitalId)) {
                hospital.getPatients().add(patient);
                return "Patient added successfully";
            }
        }
        throw new IllegalArgumentException("Hospital with " + hospitalId + " not found");
    }

    @Override
    public String updateById(Long id, Patient patient) {
        for (Hospital hospital:database.getHospitalList()){
            for (Patient p : hospital.getPatients()){
                if(p.getId().equals(id)){
                    p.setFirstName(p.getFirstName());
                    p.setLastName(p.getLastName());
                    p.setAge(p.getAge());
                    p.setGender(p.getGender());
                    return "Patient updated";
                }
            }
        }
        throw new IllegalArgumentException("Patient with " + id + " not found");
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital:database.getHospitalList()){
            for (int i = 0; i < hospital.getPatients().size(); i++) {
                if(hospital.getPatients().get(i).getId().equals(id)){
                    hospital.getPatients().remove(i);
                    System.out.println("Patient removed");
                }
            }
        }
        throw new IllegalArgumentException("Patient with " + id + " not found");
    }


}

