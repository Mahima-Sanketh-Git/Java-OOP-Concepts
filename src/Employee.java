// Super Class
public class Employee implements Comparable<Employee> {
    protected String employeeId;
    protected double baseSalary;
    protected String name;
    public Employee(String employeeId,double baseSalary,String name){
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
        this.name = name;
    }

    public Employee(){
        this.employeeId = null;
        this.baseSalary = 0.0;
        this.name = null;
    }


    //methods
    protected double getBaseSalary (){
        return baseSalary;
    }

    @Override
    public int compareTo(Employee emp){
        return this.name.compareTo(emp.name);
    }

}

// Sub Class
class Engineer extends Employee{
    private double bonus;
 public Engineer(String id,double baseSalary,String name,double bonus){
     super(id,baseSalary,name);
     this.bonus = bonus;
 }

 @Override
 public double getBaseSalary(){
   return super.getBaseSalary() + bonus; // important if we did not use super keyword when pass method of parent it will crash and get infinite rendering (StackOverflowError)
 }


 @Override
public String toString(){
 return  employeeId + " " + name;
 }


}

