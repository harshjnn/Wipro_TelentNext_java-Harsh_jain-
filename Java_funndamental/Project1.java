import java.util.Scanner;

public class Project1 {

    static class Employee {
        int empNo;
        String empName, joinDate, desigCode, dept;
        int basic, hra, it;

        Employee(int empNo, String empName, String joinDate, String desigCode, String dept, int basic, int hra, int it) {
            this.empNo = empNo;
            this.empName = empName;
            this.joinDate = joinDate;
            this.desigCode = desigCode;
            this.dept = dept;
            this.basic = basic;
            this.hra = hra;
            this.it = it;
        }
    }

    static class Designation {
        String code, name;
        int da;

        Designation(String code, String name, int da) {
            this.code = code;
            this.name = name;
            this.da = da;
        }
    }

    static Employee[] employees = {
        new Employee(1001, "Ashish", "01/04/2009", "e", "R&D", 20000, 8000, 3000),
        new Employee(1002, "Sushma", "23/08/2012", "c", "PM", 30000, 12000, 9000),
        new Employee(1003, "Rahul", "12/11/2008", "k", "Acct", 10000, 8000, 1000),
        new Employee(1004, "Chahat", "29/01/2013", "r", "Front Desk", 12000, 6000, 2000),
        new Employee(1005, "Ranjan", "16/07/2005", "m", "Engg", 50000, 20000, 20000),
        new Employee(1006, "Suman", "01/01/2000", "e", "Manufacturing", 23000, 9000, 4400),
        new Employee(1007, "Tanmay", "12/06/2006", "c", "PM", 29000, 12000, 10000)
    };

    static Designation[] designations = {
        new Designation("e", "Engineer", 20000),
        new Designation("c", "Consultant", 32000),
        new Designation("k", "Clerk", 12000),
        new Designation("r", "Receptionist", 15000),
        new Designation("m", "Manager", 40000)
    };

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Please provide an employee id as command-line argument.");
            return;
        }

        int empId = Integer.parseInt(args[0]);
        Employee emp = null;

        for (Employee e : employees) {
            if (e.empNo == empId) {
                emp = e;
                break;
            }
        }

        if (emp == null) {
            System.out.println("There is no employee with empid : " + empId);
            return;
        }

        String designation = "";
        int da = 0;
        switch (emp.desigCode) {
            case "e":
                designation = "Engineer";
                da = 20000;
                break;
            case "c":
                designation = "Consultant";
                da = 32000;
                break;
            case "k":
                designation = "Clerk";
                da = 12000;
                break;
            case "r":
                designation = "Receptionist";
                da = 15000;
                break;
            case "m":
                designation = "Manager";
                da = 40000;
                break;
            default:
                designation = "Unknown";
        }

        int salary = emp.basic + emp.hra + da - emp.it;

        System.out.println("Emp No.\tEmp Name\tDepartment\tDesignation\tSalary");
        System.out.println(emp.empNo + "\t" + emp.empName + "\t" + emp.dept + "\t" + designation + "\t" + salary);
    }
}


