package Totorial4;

import java.util.Scanner;

class Employee {
    int empId;
    String empName;
    double salary;

    Employee(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    void displayEmployee() {
        System.out.println("ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

class EmployeeDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee 1 Details");
        System.out.print("ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name1 = sc.nextLine();

        System.out.print("Salary: ");
        double sal1 = sc.nextDouble();

        System.out.println("\nEnter Employee 2 Details");
        System.out.print("ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name2 = sc.nextLine();

        System.out.print("Salary: ");
        double sal2 = sc.nextDouble();

        Employee e1 = new Employee(id1, name1, sal1);
        Employee e2 = new Employee(id2, name2, sal2);

        System.out.println("\nEmployee Details");
        e1.displayEmployee();
        e2.displayEmployee();

        sc.close();
    }
}