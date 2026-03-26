package Dao.DaoImpl;

import Dao.HospitalDao;
import Database.Database;
import Model.Hospital;
import Model.Patient;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class HospitalDaoImpl implements HospitalDao {
    private Database database;

    public HospitalDaoImpl(Database database) {
        this.database = database;
    }

    @Override
    public String addHospital(Hospital hospital) {
        database.getHospitalList().add(hospital);
        return "Hospital added";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        for (Hospital h : database.getHospitalList()){
            if(h.getId().equals(id)){
                return h;
            }
        }
        throw new IllegalArgumentException("Hospital with " + id + " not found");
    }

    @Override
    public List<Hospital> getAllHospital() {
        return database.getHospitalList();
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        for (Hospital h : database.getHospitalList()){
            if(h.getId().equals(id)){
                return h.getPatients();
            }
        }
        throw new IllegalArgumentException("Hospital with " + id + " not found");
    }

    @Override
    public String deleteHospitalById(Long id) {
        for (int i = 0; i < database.getHospitalList().size(); i++) {
            if(database.getHospitalList().get(i).getId().equals(id)){
                database.getHospitalList().remove(i);
                return "Hospital deleted";
            }
        }
        throw new IllegalArgumentException("Hospital with " + id + " not found");
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> hospitalMap = new LinkedHashMap<>();
        for (Hospital h: database.getHospitalList()){
            if(h.getAddress().equalsIgnoreCase(address)){
                hospitalMap.put(h.getHospitalName(),h);
            }
        }
        return hospitalMap;
    }
}

