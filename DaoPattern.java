import java.util.List;
import java.util.Scanner;
public class DaoPattern {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAOImpl();
		
		Scanner in = new Scanner(System.in);
		boolean running = true;
		
		while(running){
			System.out.println("\n===== EMPLOYEE MANAGEMENT =====");
            System.out.println("1. Insert employee");
            System.out.println("2. Update employee");
            System.out.println("3. Delete employee");
            System.out.println("4. Search employee by ID");
            System.out.println("5. Show all employees");
            System.out.println("6. Exit");
			
			System.out.print("Enter any num 1 to 6 : ");
			int choice = in.nextInt();
			
			switch(choice){
				case 1: //Insert
				dao.addEmployee(new Employee());
				break;
				
				case 2: //Update
				
					dao.updateEmployee();
					break;
							
				case 3: // Delete
					
					dao.deleteEmployee();
                    break;
					
				case 4: // Search by ID
				List<Employee> employees = dao.getEmployeeByID(); 
				
					if (employees.isEmpty()) {
						System.out.println("Employee not found!");
					} else {
					for (Employee e : employees) {
					System.out.println("ID      : " + e.getId());
					System.out.println("Name    : " + e.getName());
					System.out.println("Salary  : " + e.getSal());
					System.out.println("Address : " + e.getAddress());
					}
				}
				break;
 
                case 5: // Show all
				List<Employee> allEmployees = dao.getAllEmployees();
				
				if (allEmployees == null || allEmployees.isEmpty()) {
					System.out.println("No employees found!");
				} else {
					for (Employee e : allEmployees) {
						System.out.println("----------------------");
						System.out.println("ID      : " + e.getId());
						System.out.println("Name    : " + e.getName());
						System.out.println("Salary  : " + e.getSal());
						System.out.println("Address : " + e.getAddress());
					}
				}
                    break;
 
                case 6: // Exit
                    System.out.println("Thank you! Bye.");
                    running = false;                              // stops the while loop
                    break;
 
                default:
                    System.out.println("Invalid choice! Enter 1 to 6.");
			}
		}
		in.close();
    }
}