package Service.ServiceImpl;

import Dao.DaoImpl.DoctorDaoImpl;
import Dao.DoctorDao;
import Database.Database;
import Model.Doctor;
import Service.DoctorService;
import Service.GenericService;

import java.util.List;

public class DoctorServiceImpl implements DoctorService {
   private DoctorDao doctorDao;

    public DoctorServiceImpl(Database database) {
        this.doctorDao = new DoctorDaoImpl(database);
    }

    @Override
    public Doctor findDoctorById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Doctor id cannot be null");
        }
        return doctorDao.findDoctorById(id);
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        if (departmentId == null) {
            throw new IllegalArgumentException("Department id cannot be null");
        }
        if (doctorsId == null || doctorsId.isEmpty()) {
            throw new IllegalArgumentException("Doctors id list cannot be empty");
        }
        return doctorDao.assignDoctorToDepartment(departmentId, doctorsId);
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        return doctorDao.getAllDoctorsByHospitalId(id);
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Department id cannot be null");
        }
        return doctorDao.getAllDoctorsByDepartmentId(id);
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        if (hospitalId == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor cannot be null");
        }
        if (doctor.getFirstName() == null || doctor.getFirstName().isBlank()) {
            throw new IllegalArgumentException("Doctor first name cannot be empty");
        }
        if (doctor.getLastName() == null || doctor.getLastName().isBlank()) {
            throw new IllegalArgumentException("Doctor last name cannot be empty");
        }
        if (doctor.getGender() == null) {
            throw new IllegalArgumentException("Doctor gender cannot be null");
        }
        if (doctor.getExperienceYear() < 0) {
            throw new IllegalArgumentException("Experience year cannot be negative");
        }

        return doctorDao.add(hospitalId, doctor);
    }

    @Override
    public String updateById(Long id, Doctor doctor) {
        if (id == null) {
            throw new IllegalArgumentException("Doctor id cannot be null");
        }
        if (doctor == null) {
            throw new IllegalArgumentException("Doctor cannot be null");
        }
        return doctorDao.updateById(id, doctor);
    }

    @Override
    public void removeById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Doctor id cannot be null");
        }
        doctorDao.removeById(id);
    }
}
