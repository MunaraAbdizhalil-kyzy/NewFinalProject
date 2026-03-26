package Service.ServiceImpl;

import Dao.DaoImpl.PatientDaoImpl;
import Dao.PatientDao;
import Database.Database;
import Model.Patient;
import Service.GenericService;
import Service.PatientService;

import java.util.List;
import java.util.Map;

public class PatientServiceImpl implements PatientService {
    private PatientDao patientDao;

    public PatientServiceImpl(Database database) {
        this.patientDao = new PatientDaoImpl(database);
    }

    @Override
    public String add(Long hospitalId, Patient patient) {
        if (hospitalId == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }
        if (patient.getFirstName() == null || patient.getFirstName().isBlank()) {
            throw new IllegalArgumentException("Patient first name cannot be empty");
        }
        if (patient.getLastName() == null || patient.getLastName().isBlank()) {
            throw new IllegalArgumentException("Patient last name cannot be empty");
        }
        if (patient.getAge() <= 0) {
            throw new IllegalArgumentException("Patient age must be greater than 0");
        }
        if (patient.getGender() == null) {
            throw new IllegalArgumentException("Patient gender cannot be null");
        }

        return patientDao.add(hospitalId, patient);
    }

    @Override
    public String updateById(Long id, Patient patient) {
        if (id == null) {
            throw new IllegalArgumentException("Patient id cannot be null");
        }
        if (patient == null) {
            throw new IllegalArgumentException("Patient cannot be null");
        }

        return patientDao.updateById(id, patient);
    }

    @Override
    public void removeById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Patient id cannot be null");
        }
        patientDao.removeById(id);
    }

    @Override
    public String addPatientsToHospital(Long id, List<Patient> patients) {
        if (id == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        if (patients == null || patients.isEmpty()) {
            throw new IllegalArgumentException("Patients list cannot be empty");
        }

        return patientDao.addPatientsToHospital(id, patients);
    }

    @Override
    public Patient getPatientById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Patient id cannot be null");
        }
        return patientDao.getPatientById(id);
    }

    @Override
    public Map<Integer, Patient> getPatientByAge() {
        return patientDao.getPatientByAge();
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        if (ascOrDesc == null || ascOrDesc.isBlank()) {
            throw new IllegalArgumentException("Sort type cannot be empty");
        }
        return patientDao.sortPatientsByAge(ascOrDesc);
    }
}
