package Logique;

public class Employee {
    private int empID;
    private String empName;
    private int empAge;
    private String empDept;

    public Employee() {}

    public Employee(int empID, String empName, int empAge, String empDept) {
        this.empID = empID;
        this.empName = empName;
        this.empAge = empAge;
        this.empDept = empDept;
    }

    public int getEmpID() { return empID; }
    public void setEmpID(int empID) { this.empID = empID; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public int getEmpAge() { return empAge; }
    public void setEmpAge(int empAge) { this.empAge = empAge; }
    public String getEmpDept() { return empDept; }
    public void setEmpDept(String empDept) { this.empDept = empDept; }

    @Override
    public String toString() {
        return empID + " " + empName + " " + empAge + " " + empDept;
    }
}
