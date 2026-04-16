package MavenProjects.Company;

import java.util.List;
import java.util.Scanner;

import MavenProjects.Company.DAO.EmployeeDAO;
import MavenProjects.Company.DAO.UserDAO;
import MavenProjects.Company.model.Employee;
import MavenProjects.Company.model.User;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	 Scanner sc = new Scanner(System.in);
         UserDAO userDAO = new UserDAO();
         EmployeeDAO empDAO = new EmployeeDAO();
         
         int choice;

        do {
        	
        	 System.out.println("**** Company System ****");
        	 System.out.println("1.Register \n2.Login \n3.Exit");
              choice = sc.nextInt();

             if (choice == 1) {
                 User user = new User();
                 System.out.print("Username: ");
                 user.setUsername(sc.next());
                 System.out.print("Password: ");
                 user.setPassword(sc.next());
                 System.out.print("Role (HR/EMPLOYEE): ");
                 user.setRole(sc.next());

                 userDAO.register(user);
                 System.out.println("Registered!");
                 
                 if(user.getRole().equalsIgnoreCase("EMPLOYEE")) {
                	 System.out.println("Your Id :"+ user.getId());
                 }
             }

             else if (choice == 2) {
                 System.out.print("Username: ");
                 String u = sc.next();
                 System.out.print("Password: ");
                 String p = sc.next();

                 User user = userDAO.login(u, p);

                 if (user != null) {

                     if (user.getRole().equalsIgnoreCase("HR")) {
                         System.out.println("Welcome HR");

                       int ch;
                       do {
                    	   System.out.println("** HR Dashboard **");
                           System.out.println("1. Add Employee \n 2.View all Employees \n 3.Delete Employee \n4.Exit");
                           ch=sc.nextInt();
                           sc.nextLine();
                           
                           switch(ch) {
                           case 1: 
                           {Employee e = new Employee();
                           System.out.println("Add Employee Details:");
                           System.out.print("Enter Name : ");
                           String name=sc.nextLine();
                           e.setName(name);
                           
                           
                           System.out.print("Enter Department : ");
                           String dept=sc.nextLine();
                           e.setDepartment(dept);
                           
                           System.out.print("Enter Salary : ");
                           double sal=sc.nextDouble();
                           e.setSalary(sal);

                           empDAO.addEmployee(e);
                           
                           System.out.println("Employee Added Successfully");
                           
                           break;
                           }
                           
                           case 2:{
                               List<Employee> list = empDAO.getAllEmployees();
                               list.forEach(emp -> System.out.println(emp.getId()+" "+emp.getName()+" "+emp.getDepartment()+"\n"));
                        	   break;
                           }
                           
                           case 3:{
                        	   System.out.println("enter Employee id to Delete:");
                        	   int id=sc.nextInt();
                        	   if(empDAO.getEmployee(id)!=null) {
                        		   empDAO.deleteEmployee(id);
                        		   System.out.println("Employee Deleted Successfully!!");
                        	   }
                        	   else {
                        		   System.out.println("Employee not Found !");
                        	   }
                        	   
                        	   break;
                           }
                        	   
                           
                           case 4:{
                        	   System.out.println("Logged out !!");
                        	   break;
                           }
                           
                           
                           
                           }
                          
                     
                       }while(ch!=4);
                        

                     } else {
                         System.out.println("Welcome Employee");
                         int c;
                         do {
                        	 System.out.println("** Employee Dashboard **");
                             System.out.println("1. view your Profile\n 2. Log Out");
                             c=sc.nextInt();
                             
                             if(c==1) {
                                 System.out.println("Enter your ID to View your Profile:");
                                 int id=sc.nextInt();

                                 Employee emp = empDAO.getEmployee(id);
                                 if (emp != null) {
                                     System.out.println(emp.getId()+" "+emp.getName()+" "+emp.getDepartment()+" "+emp.getSalary());
                                 }
                             }
                         }while(c!=2);
                     }

                 } else {
                     System.out.println("Invalid login");
                 }
             }
        	
        }while(choice!=3);
     }
}
