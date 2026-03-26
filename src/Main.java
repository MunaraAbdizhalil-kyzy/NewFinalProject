import Dao.DaoImpl.DepartmentDaoImpl;
import Dao.DaoImpl.DoctorDaoImpl;
import Dao.DaoImpl.HospitalDaoImpl;
import Dao.DaoImpl.PatientDaoImpl;
import Dao.DepartmentDao;
import Dao.DoctorDao;
import Dao.HospitalDao;
import Dao.PatientDao;
import Database.Database;
import Model.Department;
import Model.Doctor;
import Model.Enum.Gender;
import Model.Hospital;
import Model.Patient;
import Service.DepartmentService;
import Service.DoctorService;
import Service.HospitalService;
import Service.PatientService;
import Service.ServiceImpl.DepartmentServiceImpl;
import Service.ServiceImpl.DoctorServiceImpl;
import Service.ServiceImpl.HospitalServiceImpl;
import Service.ServiceImpl.PatientServiceImpl;

import javax.print.Doc;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Database database = new Database();
    Scanner scanner = new Scanner(System.in);
    HospitalService hospitalService = new HospitalServiceImpl(database);
    DoctorService doctorService = new DoctorServiceImpl(database);
    DepartmentService departmentService = new DepartmentServiceImpl(database);
    PatientService patientService = new PatientServiceImpl(database);

    while (true) {
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        try {
            switch (choice) {
                case 1: {
                    System.out.println("Hospital name: ");
                    String hospitalName = scanner.nextLine();
                    System.out.print("Address: ");
                    String address = scanner.nextLine();
                    System.out.println(hospitalService.addHospital(
                            new Hospital(hospitalName,
                                    address,
                                    new ArrayList<>(),
                                    new ArrayList<>(),
                                    new ArrayList<>())));
                    break;
                }
                case 2: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(hospitalService.findHospitalById(id));
                    break;
                }
                case 3: {
                    System.out.println("All hospitals");
                    List<Hospital> hospitals = hospitalService.getAllHospital();
                    for (Hospital hospital : hospitals) {
                        System.out.println(hospital);
                    }
                    break;
                }
                case 4: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(hospitalService.deleteHospitalById(id));
                    break;
                }
                case 5: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    List<Patient> patientList = hospitalService.getAllPatientFromHospital(id);
                    for (Patient patient : patientList)
                        System.out.println(patient);
                    break;
                }
                case 6: {
                    System.out.println("Address: ");
                    String address = scanner.nextLine();
                    Map<String, Hospital> hospitalMap = hospitalService.getAllHospitalByAddress(address);
                    for (Map.Entry<String, Hospital> entry : hospitalMap.entrySet()) {
                        System.out.println(entry.getKey() + " - " + entry.getValue());
                    }
                    break;
                }
                case 7: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("Department name: ");
                    String depName = scanner.nextLine();

                    Department department = new Department(depName, new ArrayList<>());
                    System.out.println(departmentService.add(id, department));
                    break;
                }
                case 8: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    List<Department> departmentList = departmentService.getAllDepartmentByHospital(id);
                    for (Department department : departmentList) {
                        System.out.println(department);
                    }
                    break;
                }
                case 9: {
                    System.out.println("Department name: ");
                    String depName = scanner.nextLine();
                    System.out.println(departmentService.findDepartmentByName(depName));
                    break;
                }
                case 10: {
                    System.out.println("Department ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("New department name: ");
                    String newName = scanner.nextLine();

                    Department newDep = new Department(newName, new ArrayList<>());
                    System.out.println(departmentService.updateById(id, newDep));
                    break;
                }
                case 11: {
                    System.out.println("Department ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    doctorService.removeById(id);
                    break;
                }
                case 12: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("Doctor firstname");
                    String firstName = scanner.nextLine();

                    System.out.println("Doctor lastname");
                    String lastName = scanner.nextLine();

                    System.out.println("Gender (MALE/FEMALE): ");
                    Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                    System.out.println("Experience year: ");
                    int extYear = scanner.nextInt();
                    scanner.nextLine();

                    Doctor doctor = new Doctor(firstName, lastName, gender, extYear);
                    System.out.println(doctorService.add(id, doctor));

                    break;
                }
                case 13: {
                    System.out.println("Doctor ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(doctorService.findDoctorById(id));
                    break;
                }
                case 14: {
                    System.out.println("Department ID: ");
                    long id = scanner.nextLong();

                    System.out.println("How many doctors?");
                    int count = scanner.nextInt();

                    List<Long> doctorIds = new ArrayList<>();

                    for (int i = 0; i < count; i++) {
                        System.out.print("Doctor id " + (i + 1) + ": ");
                        long doctorId = scanner.nextLong();
                        doctorIds.add(doctorId);
                    }

                    System.out.println(doctorService.assignDoctorToDepartment(id, doctorIds));
                    break;
                }
                case 15: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    List<Doctor> doctorList = doctorService.getAllDoctorsByHospitalId(id);
                    for (Doctor doctor : doctorList) {
                        System.out.println(doctor);
                    }
                    break;
                }
                case 16: {
                    System.out.println("Department ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    List<Doctor> doctorList = doctorService.getAllDoctorsByDepartmentId(id);
                    for (Doctor doctor : doctorList) {
                        System.out.println(doctor);
                    }
                    break;
                }
                case 17: {
                    System.out.println("Doctor ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("New doctor firstname: ");
                    String firstName = scanner.nextLine();

                    System.out.println("New doctor lastname");
                    String lastName = scanner.nextLine();

                    System.out.println("Gender (MALE/FEMALE)");
                    Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                    System.out.println("Experience year");
                    int extYear = scanner.nextInt();

                    Doctor doctor = new Doctor(firstName, lastName, gender, extYear);
                    System.out.println(doctorService.updateById(id, doctor));
                    break;
                }
                case 18: {
                    System.out.println("Doctor ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    doctorService.removeById(id);
                    break;
                }
                case 19: {
                    System.out.println("Hospital ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.println("Patient firstname: ");
                    String firstName = scanner.nextLine();

                    System.out.println("Patient lastname: ");
                    String lastName = scanner.nextLine();

                    System.out.println("Patient age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Gender(MALE/FEMALE): ");
                    Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                    Patient patient = new Patient(firstName, lastName, age, gender);
                    System.out.println(patientService.add(id, patient));

                    break;
                }
                case 20: {
                    System.out.print("Hospital ID: ");
                    Long hospitalId = scanner.nextLong();
                    scanner.nextLine();

                    System.out.print("How many patients: ");
                    int count = scanner.nextInt();
                    scanner.nextLine();

                    List<Patient> patients = new ArrayList<>();

                    for (int i = 0; i < count; i++) {
                        System.out.print("Patient first name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Patient last name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Gender (MALE/FEMALE): ");
                        Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                        patients.add(new Patient(firstName, lastName, age, gender));
                    }

                    System.out.println(patientService.addPatientsToHospital(hospitalId, patients));
                    break;
                }
                case 21: {
                    System.out.print("Patient ID: ");
                    Long patientId = scanner.nextLong();
                    scanner.nextLine();
                    System.out.println(patientService.getPatientById(patientId));
                    break;
                }

                case 22: {
                    Map<Integer, Patient> map = patientService.getPatientByAge();
                    for (Map.Entry<Integer, Patient> entry : map.entrySet()) {
                        System.out.println(entry.getKey() + " - " + entry.getValue());
                    }
                    break;
                }
                case 23: {
                    System.out.print("Sort by age (asc/desc): ");
                    String sort = scanner.nextLine();

                    List<Patient> patients = patientService.sortPatientsByAge(sort);
                    for (Patient patient : patients) {
                        System.out.println(patient);
                    }
                    break;
                }
                case 24: {
                    System.out.print("Patient ID: ");
                    Long patientId = scanner.nextLong();
                    scanner.nextLine();

                    System.out.print("New firstname: ");
                    String firstName = scanner.nextLine();

                    System.out.print("New lastname: ");
                    String lastName = scanner.nextLine();

                    System.out.print("Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Gender (MALE/FEMALE): ");
                    Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

                    Patient newPatient = new Patient(firstName, lastName, age, gender);
                    System.out.println(patientService.updateById(patientId, newPatient));

                    break;
                }
                case 25: {
                    System.out.print("Patient ID: ");
                    Long patientId = scanner.nextLong();
                    scanner.nextLine();

                    patientService.removeById(patientId);
                    break;
                }

                case 0: {
                    boolean isTrue = false;
                    System.out.println("Program finished");
                    break;
                }

                default:
                    System.out.println("Wrong number!");
            }
        }catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public static void menu(){
    System.out.println("""
                        ===== MENU =====
                     1. Add hospital
                     2. Find hospital by id
                     3. Get all hospitals
                     4. Delete hospital by id
                     5. Get all patients from hospital
                     6. Get hospitals by address
                     
                     7. Add department to hospital
                     8. Get all departments by hospital id
                     9. Find department by name
                     10. Update department by id
                     11. Remove department by id
                     
                     12. Add doctor to hospital
                     13. Find doctor by id
                     14. Assign doctors to department
                     15. Get all doctors by hospital id
                     16. Get all doctors by department id
                     17. Update doctor by id
                     18. Remove doctor by id
            
                     19. Add patient to hospital
                     20. Add patients list to hospital
                     21. Get patient by id
                     22. Get patient by age map
                     23. Sort patients by age
                     24. Update patient by id
                     25. Remove patient by id
                       
                     0. Exit
            """);
}
