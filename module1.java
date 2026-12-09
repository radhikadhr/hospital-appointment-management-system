import java.util.*;

class DoctorsRecords {
    int ID;
    String Doctor_name;
    String Specialization;
    int Fee;

    DoctorsRecords(int ID, String Doctor_name, String Specialization, int Fee) {
        this.ID = ID;
        this.Doctor_name = Doctor_name;
        this.Specialization = Specialization;
        this.Fee = Fee;
    }
}

class Patient {
    int Patient_ID;
    String Patient_name;

    Patient(int Patient_ID, String Patient_name) {
        this.Patient_ID = Patient_ID;
        this.Patient_name = Patient_name;
    }
}

public class module1 {
    public static void main(String args[]) {
        ArrayList<DoctorsRecords> ls1 = new ArrayList<>(
                List.of(
                        new DoctorsRecords(101, "Dr. Amit", "Cardiologist", 800),
                        new DoctorsRecords(102, "Dr. Priya", "Dermatologist", 600),
                        new DoctorsRecords(103, "Dr. Rahul", "Neurologist", 1000),
                        new DoctorsRecords(104, "Dr. Neha", "Dentist", 500),
                        new DoctorsRecords(105, "Dr. Karan", "Orthopedic", 700)

                ));
        ArrayList<Patient> ls2 = new ArrayList<>(
                List.of(new Patient(1, "Ramesh Sood"),
                        new Patient(2, "Aakash Sharma"),
                        new Patient(3, "Rama Yadav"),
                        new Patient(4, "Amaya Khan")));
        System.out.println("The doctor names are as follows:");
        ls1.stream().map(s -> s.Doctor_name).forEach(System.out::println);
        System.out.println();
        ls1.stream().filter(s -> s.Specialization == "Cardiologist").map(s -> Map.of(s.ID, s.Doctor_name))
                .forEach(System.out::println);
        System.out.println("\nThe doctors whose consultation fee is greater than 600 are as follows: ");
        ls1.stream().filter(s -> s.Fee > 600).forEach(
                s -> System.out.println(s.ID + " " + s.Doctor_name));
        System.out.println("\nThe doctors in sorted order acc to its consultation fee: ");

        ls1.stream().sorted(Comparator.comparing(s -> s.Fee))
                .forEach(s -> System.out.println("Name: " + s.Doctor_name + "  Fee: " + s.Fee));
        System.out.println("\nThe Patient name whose patient id is 3 is : ");
        ls2.stream().filter(p -> p.Patient_ID == 3).map(p -> p.Patient_name).forEach(System.out::println);
    }

}