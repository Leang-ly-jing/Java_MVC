package view;

import dto.EmployeeCreateRequest;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class EmployeeView {

    private final Scanner scanner = new Scanner(System.in);

    public EmployeeCreateRequest createEmployee() {
        System.out.println("=== [[ Employee Creation ]] ===");
        System.out.print("[+] Input First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("[+] Input Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("[+] Input Salary: ");
        Double salary = Double.parseDouble(scanner.nextLine());

        System.out.print("[+] Input Hire Date(yyyy-MM-dd): ");
        String hireDate = scanner.nextLine();

        String[] parts = hireDate.split("-");
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int dayOfMonth = Integer.parseInt(parts[2]);

//        DateTimeFormatter hireDateFmt = DateTimeFormatter
//                .ofPattern("dd-MM-yyyy");
        LocalDate hire = LocalDate.of(year, month, dayOfMonth);

        return new EmployeeCreateRequest(
                firstName, lastName, salary, hire
        );
    }

}
