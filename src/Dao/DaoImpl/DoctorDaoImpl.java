package Dao.DaoImpl;

import Dao.DoctorDao;
import Dao.GenericDao;
import Database.Database;
import Model.Department;
import Model.Doctor;
import Model.Hospital;

import java.util.ArrayList;
import java.util.List;

public class DoctorDaoImpl implements DoctorDao {
    private Database database;

    public DoctorDaoImpl(Database database) {
        this.database = database;
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        for (Hospital hospital: database.getHospitalList()){
            if (hospital.getId().equals(hospitalId)){
                hospital.getDoctors().add(doctor);
                return "Doctor added successfully";
            }
        }
        throw new IllegalArgumentException("Hospital with " + hospitalId + " not found");
    }

    @Override
    public Doctor findDoctorById(Long id) {
        for (Hospital hospital : database.getHospitalList()){
            for (Doctor doctor : hospital.getDoctors()){
                if(doctor.getId().equals(id)){
                    return doctor;
                }
            }
        }
        throw new IllegalArgumentException("Doctor with " + id + " not found");
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        Department foundDep = null;
        List<Doctor> foundDoc = new ArrayList<>();
        for (Hospital hospital : database.getHospitalList()) {
            for (Department d : hospital.getDepartments()) {
                if (d.getId().equals(departmentId)) {
                    foundDep = d;
                    break;
                }
            }
        }
        if (foundDep == null) {
            return "Department not found";
        }

        for (Hospital hospital : database.getHospitalList()) {
            for (Doctor doctor : hospital.getDoctors()) {
                if (doctorsId.contains(doctor.getId())) {
                    foundDoc.add(doctor);
                }
            }
        }
        if (foundDoc.isEmpty()) {
            return "Doctors not found";
        }
        foundDep.getDoctors().addAll(foundDoc);
        return "Doctors assigned to department";
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long id) {
        for (Hospital hospital : database.getHospitalList()){
            if(hospital.getId().equals(id)){
                return hospital.getDoctors();
            }
        }
        throw new IllegalArgumentException("Hospital with " + id + " not found");
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long id) {
        for (Hospital hospital : database.getHospitalList()){
            for (Department department: hospital.getDepartments()){
                if(department.getId().equals(id)){
                    return department.getDoctors();
                }
            }
        }
        throw new IllegalArgumentException("Department with " + id + " not found");
    }


    @Override
    public String updateById(Long id, Doctor doctor) {
        for (Hospital hospital: database.getHospitalList()){
            for (Doctor doc: hospital.getDoctors()){
                if (doc.getId().equals(id)){
                    doc.setFirstName(doctor.getFirstName());
                    doc.setLastName(doctor.getLastName());
                    doc.setGender(doctor.getGender());
                    doc.setExperienceYear(doctor.getExperienceYear());
                    return "Doctor updated";
                }
            }
        }
        throw new IllegalArgumentException("Doctor with " + id + " not found");
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital:database.getHospitalList()){
            for (int i = 0; i < hospital.getDoctors().size(); i++) {
                if(hospital.getDoctors().get(i).getId().equals(id)){
                    hospital.getDoctors().remove(i);
                    System.out.println("Doctor removed");
                }
            }
        }
        throw new IllegalArgumentException("Doctor with " + id + " not found");
    }


}
