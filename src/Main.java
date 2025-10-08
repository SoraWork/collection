import entities.*;
import service.BankSystemService;
import service.impl.EmployeeServiceImpl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Main {

    public static void main(String[] args) {
        /*       Account[] accounts = {
                new SavingsAccount("SV001", "Nguyễn Văn A", 10000, 0.05),
                new CheckingAccount("CK001", "Trần Thị B", 5000, 2000)
        };

        accounts[0].withdraw(3000, "Rút tiết kiệm khẩn");
        accounts[1].withdraw(1000, "Rút vãng lai thường");

        BankSystemService.processWithdrawals(accounts, 3000);
*/
        EmployeeServiceImpl service  = new EmployeeServiceImpl();
//
//        service.addEmployee(new Employee(1, "Phong", "Nguyen"));
//        service.addEmployee(List.of(
//                new Employee(2, "Linh", "Tran"),
//                new Employee(3, "Huy", "Le")
//        ));
//
//        for (Employee e : service.getEmployees()) {
//            System.out.println(e.getId() + " - " + e.getFirstName() + " " + e.getLastName());
//        }
//
//        Employee e1 = new FullTimeEmployee(1, "Phong", "Nguyen", 1500);
//        Employee e2 = new PartTimeEmployee(2, "Linh", "Tran", 80, 10);
//
//        ((FullTimeEmployee) e1).setBaseSalary(2999);
//        System.out.println(e1.getFirstName() + " " + e1.getLastName() + " salary: " + e1.calculateSalary());
//        System.out.println(e2.getFirstName() + " " + e2.getLastName() + " salary: " + e2.calculateSalary());

        EmployeeServiceImpl employeeService  = new EmployeeServiceImpl();

        // Thêm nhân viên
        employeeService.addEmployee(new FullTimeEmployee(1, "Phong", "Nguyen", 1500));
        employeeService.addEmployee(new PartTimeEmployee(3, "Linh", "Tran", 80, 10));
        employeeService.addEmployee(List.of(
                new FullTimeEmployee(2, "Huy", "Le", 2000),
                new PartTimeEmployee(4, "An", "Pham", 100, 15),
                new PartTimeEmployee(5, "An", "An", 100, 15),
                new PartTimeEmployee(6, "An", "Bin", 100, 15)
        ));

        // In danh sách ban đầu
        System.out.println("=== Danh sách nhân viên ban đầu ===");
        for (Employee e : employeeService.getEmployees()) {
            System.out.println(e);
        }

        // 1. Sắp xếp theo Comparable (id)
        List<Employee> listEmployee = new ArrayList<>(employeeService.getEmployees());
        Collections.sort(listEmployee);
        System.out.println("\n=== Sắp xếp theo ID (Comparable) ===");
        listEmployee.forEach(System.out::println);

        // 2. Sắp xếp theo FirstName rồi đến LastName (dùng Comparator trong Employee)
        listEmployee.sort(new Employee());
        System.out.println("\n=== Sort by FirstName and LastName ===");
        listEmployee.forEach(System.out::println);

        // 3. Sắp xếp theo firstName (Comparator)
        listEmployee.sort(Employee.compareByFirstName);
        System.out.println("\n=== Sắp xếp theo FirstName (Comparator) ===");
        listEmployee.forEach(System.out::println);

        // 4. Sắp xếp theo lastName (Comparator)
        listEmployee.sort(Employee.compareByLastName);
        System.out.println("\n=== Sắp xếp theo LastName (Comparator) ===");
        listEmployee.forEach(System.out::println);

        // 5. Sắp xếp theo firstName rồi Sắp xếp theo lastName
        listEmployee.sort(Employee.compareByFirstAndLastName);
        System.out.println("\n=== Sắp xếp theo FirstName,LastName ===");
        listEmployee.forEach(System.out::println);

        Employee e1 = new Employee(1, "Phong", "Nguyen");
        Employee e2 = new Employee(1, "Phong", "Nguyen");
        Employee e3 = new Employee(2, "Huy", "Le");

        System.out.println("\n=== Kiểm tra equals() ===");
        System.out.println("e1.equals(e2): " + e1.equals(e2)); // true
        System.out.println("e1.equals(e3): " + e1.equals(e3)); // false

        System.out.println("\n=== hashCode() của e1 và e2 ===");
        System.out.println("e1.hashCode(): " + e1.hashCode());
        System.out.println("e2.hashCode(): " + e2.hashCode());

    }
    }


