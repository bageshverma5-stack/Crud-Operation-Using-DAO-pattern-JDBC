import java.util.List;
public interface EmployeeDAO{
	
	void addEmployee(Employee e);
	public List<Employee> getEmployeeByID();
	public List<Employee> getAllEmployees();
	void updateEmployee();
	void deleteEmployee();
}