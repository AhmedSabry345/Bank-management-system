package Person;

import java.time.LocalDate;
public class Employee {
    private String Employee_Id;
    private String Position;
    protected double baseSalary;
    protected  double bonus=0;    //مناقشه
    protected  double deductions =0;//مناقشه
    private LocalDate hire_date ;

    public Employee(String employee_Id, String position) {
        Employee_Id = employee_Id;
        Position = position;
    }

    public String getPosition() {
        return Position;
    }

    public void setPosition(String position) {
        Position = position;
    }

    public String getEmployee_Id() {
        return Employee_Id;
    }

    public void setEmployee_Id(String employee_Id) {
        Employee_Id = employee_Id;
    }

    public LocalDate getHire_date() {
        return hire_date;
    }

    public void setHire_date(LocalDate hire_date) {
        this.hire_date = hire_date;
    }

    public double get_netsalary(){
        return this.base_salary + this.bonus - this.deductions;
    }

    public void view_salary_details(){
        // base salary , deductions , bonus 

        System.out.println("\t\t\tsalary details");
        for (int i = 0; i < 100; i++){
            System.out.println("=")
        }
        
        System.out.println("base salary => " + this.base_salary);
        System.out.println("this month bonus => " + this.bonus);
        System.out.println("this month deductions  => " + this.deductions);
    }

}