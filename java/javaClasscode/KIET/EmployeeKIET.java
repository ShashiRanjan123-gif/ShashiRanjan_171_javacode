package KIET;
public class EmployeeKIET{
   public String name;
   private int id;
   protected int salary;
   String Department;

   void employeeDetails() {
      System.out.println("Details of the employees are: " + this.id + " " + this.name + " " + this.salary + " " + this.Department);
   }

   public static void main(String[] args) {
      EmployeeKIET var1 = new EmployeeKIET();
      var1.name = "Shashi";
      var1.id = 171;
      var1.salary = 35646845;
      var1.Department = "AI-ML";
      var1.employeeDetails();
   }
}

