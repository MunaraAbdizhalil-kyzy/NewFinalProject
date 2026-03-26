package Service.ServiceImpl;

import Dao.DaoImpl.DepartmentDaoImpl;
import Dao.DepartmentDao;
import Database.Database;
import Model.Department;
import Service.DepartmentService;
import Service.GenericService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {
   private DepartmentDao departmentDao;

    public DepartmentServiceImpl(Database database) {
        this.departmentDao = new DepartmentDaoImpl(database);
    }

    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        return departmentDao.getAllDepartmentByHospital(id);
    }

    @Override
    public Department findDepartmentByName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }

        return departmentDao.findDepartmentByName(name);
    }

    @Override
    public String add(Long hospitalId, Department department) {
        if (hospitalId == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        if (department.getDepartmentName() == null || department.getDepartmentName().isBlank()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }
        return departmentDao.add(hospitalId, department);
    }

    @Override
    public String updateById(Long id, Department department) {
        if (id == null) {
            throw new IllegalArgumentException("Department id cannot be null");
        }
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        if (department.getDepartmentName() == null || department.getDepartmentName().isBlank()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }
        return departmentDao.updateById(id, department);
    }

    @Override
    public void removeById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Department id cannot be null");
        }
        departmentDao.removeById(id);
    }
}
