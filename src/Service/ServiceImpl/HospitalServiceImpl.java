package Service.ServiceImpl;

import Dao.DaoImpl.HospitalDaoImpl;
import Dao.HospitalDao;
import Database.Database;
import Model.Hospital;
import Model.Patient;
import Service.HospitalService;

import java.util.List;
import java.util.Map;

public class HospitalServiceImpl implements HospitalService {
    private HospitalDao hospitalDao;

    public HospitalServiceImpl(Database database) {
        this.hospitalDao = new HospitalDaoImpl(database);
    }

    @Override
    public String addHospital(Hospital hospital) {

        if (hospital == null) {
            throw new IllegalArgumentException("Hospital cannot be null");
        }
        if (hospital.getId() == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        if (hospital.getHospitalName() == null || hospital.getHospitalName().isBlank()) {
            throw new IllegalArgumentException("Hospital name cannot be empty");
        }
        if (hospital.getAddress() == null || hospital.getAddress().isBlank()) {
            throw new IllegalArgumentException("Hospital address cannot be empty");
        }
        return hospitalDao.addHospital(hospital);
    }

    @Override
    public Hospital findHospitalById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        return hospitalDao.findHospitalById(id);
    }

    @Override
    public List<Hospital> getAllHospital() {
        return hospitalDao.getAllHospital();
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        return hospitalDao.getAllPatientFromHospital(id);
    }

    @Override
    public String deleteHospitalById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Hospital id cannot be null");
        }
        return hospitalDao.deleteHospitalById(id);
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        return hospitalDao.getAllHospitalByAddress(address);

    }
}
