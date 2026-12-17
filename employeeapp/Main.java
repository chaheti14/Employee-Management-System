
package employeeapp;

import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println(id + "  " + name + "  " + salary);
    }
}

// Inheritance
class Manager extends Employee {
    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    void display() {
        System.out.println(id + "  " + name + "  " +
                           salary + "  Manager");
    }
}

// Multithreading
class SalaryThread extends Thread {
    Employee emp[];
    int count;

    SalaryThread(Employee emp[], int count) {
        this.emp = emp;
        this.count = count;
    }

    public void run() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += emp[i].salary;
        }

        System.out.println("Average Salary: " + total / count);
    }
}

public class Main {
    public static void main(String[] args)
            throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter maximum employees: ");
        int n = sc.nextInt();

        Employee emp[] = new Employee[n];
        int count = 0;
        int choice = 0;

        while (choice != 4) {

            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Average Salary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                if (count < n) {
                    System.out.print("Enter ID, Name and Salary: ");

                    int id = sc.nextInt();
                    String name = sc.next();
                    double salary = sc.nextDouble();

                    System.out.print("1. Employee  2. Manager: ");
                    int type = sc.nextInt();

                    if (type == 2) {
                        emp[count] = new Manager(id, name, salary);
                    } else {
                        emp[count] = new Employee(id, name, salary);
                    }

                    count++;
                    System.out.println("Employee Added Successfully!");
                } else {
                    System.out.println("Employee limit reached!");
                }

            } else if (choice == 2) {
                System.out.println("ID  Name  Salary  Designation");

                for (int i = 0; i < count; i++) {
                    emp[i].display();
                }

            } else if (choice == 3) {
                if (count > 0) {
                    SalaryThread t = new SalaryThread(emp, count);
                    t.start();
                    t.join();
                } else {
                    System.out.println("No employees available!");
                }

            } else if (choice == 4) {
                System.out.println("Application Closed!");

            } else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}

