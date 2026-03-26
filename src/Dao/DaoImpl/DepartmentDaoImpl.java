package Dao.DaoImpl;

import Dao.DepartmentDao;
import Dao.GenericDao;
import Database.Database;
import Model.Department;
import Model.Hospital;

import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao {
    private Database database;

    public DepartmentDaoImpl(Database database) {
        this.database = database;
    }

    @Override
    public String add(Long hospitalId, Department department) {
        for (Hospital hospital : database.getHospitalList()){
            if(hospital.getId().equals(hospitalId)){
                hospital.getDepartments().add(department);
                return "Department added successfully";
            }
        }
        throw new IllegalArgumentException("Hospital with " + hospitalId + " not found");
    }

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        for (Hospital hospital : database.getHospitalList()){
            if(hospital.getId().equals(id)){
                return hospital.getDepartments();
            }
        }
        throw new IllegalArgumentException("Department with " + id + " not found");
    }

    @Override
    public Department findDepartmentByName(String name) {
        for (Hospital hospital : database.getHospitalList()){
            for (Department department: hospital.getDepartments()){
                if(department.getDepartmentName().equals(name)){
                    return department;
                }
            }
        }
        throw new IllegalArgumentException("Department with " + name + " not found");
    }



    @Override
    public String updateById(Long id, Department department) {
        for (Hospital hospital: database.getHospitalList()){
            for (Department dep : hospital.getDepartments()){
                if(dep.getId().equals(id)){
                    dep.setDepartmentName(department.getDepartmentName());
                    dep.setDoctors(department.getDoctors());
                    return "Department updated";
                }
            }
        }throw new RuntimeException("Department not found");
    }

    @Override
    public void removeById(Long id) {
        for (Hospital hospital : database.getHospitalList()){
            for (int i = 0; i < hospital.getDepartments().size(); i++) {
                if(hospital.getDepartments().get(i).getId().equals(id)){
                    hospital.getDepartments().remove(i);
                }
                System.out.println("Department removed");
            }
        }throw new IllegalArgumentException("Department with " + id + " not found");
    }
}
