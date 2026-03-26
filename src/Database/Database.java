package Database;

import Model.Hospital;

import java.util.ArrayList;
import java.util.List;

public class Database {
    private List<Hospital> hospitalList = new ArrayList<>();

    public Database(List<Hospital> hospitalList) {
        this.hospitalList = hospitalList;
    }

    public Database() {
    }

    public List<Hospital> getHospitalList() {
        return hospitalList;
    }

    public void setHospitalList(List<Hospital> hospitalList) {
        this.hospitalList = hospitalList;
    }
}

