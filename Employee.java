class Employee 
{
    String name;
    int id;
    int salary;
    String email;
    String role;
    static String company="google";

    public Employee(String name,int id,float salary,String email,String role)
    {
        this.name=name;
        this.id=id;
        this.salary=salary;
        this.email=email;
        this.role=role;
        
    }
     void displayDetails()
    {
    System.out.println("Name is"+this.name);
    System.out.println("Id is"+this.id);
    System.out.println("Salary is"+this.salary);
    System.out.println("Email is"+this.email);
    System.out.println("Role is"+this.role);
    System.out.println("Company name is"+this.Employee.Company);
      }
    }
    public class EmpDisplay{
    public static void main(String args[])
    {
    Employee e1 = new Employee("Harshika",101,"80000f","harshikaukanti@gmail.com","Dev");
    e1.displayDetails();
    Employee e2 = new Employee("Vignesh",102,"100000f","vigneshukanti@gmail.com","Dev");
    e2.displayDetails();
}
}
