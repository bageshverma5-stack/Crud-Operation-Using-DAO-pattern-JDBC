import java.sql.*;
import java.util.Scanner;
import java.util.*;
class EmployeeDAOImpl implements EmployeeDAO
{
	Scanner in = new Scanner(System.in);
	//Insert
	@Override
	public void addEmployee(Employee e){
		while(true){
			System.out.println("Enter emp id : ");
			int e_id = in.nextInt();
			
			in.nextLine();
			
			System.out.println("Enter emp name : ");
			String e_name = in.nextLine();
			
			System.out.println("Enter emp salary : ");
			double e_sal = in.nextDouble();
			
			in.nextLine();
			
			System.out.println("Enter emp address : ");
			String e_address = in.nextLine();
		
			String sql = "INSERT INTO emp(e_id, e_name, e_sal, e_address) VALUES(?,?,?,?)";
		
			try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			
				ps.setInt(1, e_id);
				ps.setString(2, e_name);
				ps.setDouble(3, e_sal);
				ps.setString(4, e_address);
				int rows = ps.executeUpdate();
				
				System.out.println(rows > 0 ? "Employee added successfully!"
                                        : "Employee was not added.");
										
				System.out.println("Do you want toinsert more record [yes/No]");
				String option = in.next();
				if(option.equalsIgnoreCase("No"))
				{
					break;
				}
			}
			catch (SQLException e1) {
				System.out.println("Insert failed: " + e1.getMessage());
				break;
			}
		}
		
	}
	
	//Update
	@Override
	public void updateEmployee(){

			System.out.print("Enter employee ID to update: ");
			int e_id = in.nextInt();

			in.nextLine();
			System.out.print("Enter new employee name: ");
			String e_name = in.nextLine();

			System.out.print("Enter new salary: ");
			double e_sal = in.nextDouble();

			in.nextLine();
			System.out.print("Enter new address: ");
			String e_address = in.nextLine();
			
		String sql = "UPDATE emp SET e_name = ?, e_sal = ?, e_address = ? WHERE e_id = ?";
		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)){
				
				ps.setString(1, e_name);
				ps.setDouble(2, e_sal);
				ps.setString(3, e_address);
				ps.setInt(4, e_id);
				int rows = ps.executeUpdate();
				
				System.out.println(rows > 0 ? "Employee updated successfully!"
                                        : "Employee was not updated.");
			}catch (SQLException e1){
            e1.printStackTrace();
        }
	}
	
	//Delete
	@Override
	public void deleteEmployee(){
		 
		 System.out.print("Enter employee ID to delete: ");
		 int e_id = in.nextInt();
					
		String sql = "DELETE FROM emp WHERE e_id = ?";
		try(Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setInt(1, e_id);
			int rows = ps.executeUpdate();
				
			System.out.println(rows > 0 ? "Employee deleted successfully!"
                                        : "Employee was not deleted.");
		}catch (SQLException e1){
            e1.printStackTrace();
        }
	}
	
	//getEmployeeById
	@Override
	public List<Employee> getEmployeeByID(){
		
		 List<Employee> employees = new ArrayList<>();

		System.out.print("Enter employee ID to search: ");
		int e_id = in.nextInt();
		in.nextLine();
			
		String sql = "SELECT * FROM emp WHERE e_id = ?";
		
		try(Connection con = DBConnection.getConnection();
		PreparedStatement ps = con.prepareStatement(sql);
		){
			
			ps.setInt(1, e_id);
			
			try(ResultSet rs = ps.executeQuery();){
				while(rs.next()){
				Employee emp = new Employee();
				
				emp.setId(rs.getInt("e_id"));
				emp.setName(rs.getString("e_name"));
				emp.setSal(rs.getDouble("e_sal"));
				emp.setAddress(rs.getString("e_address"));

				employees.add(emp);
			}
		}	
		}catch(SQLException e1){
			e1.printStackTrace();
		}
		return employees;
	}
	
	
	//getAllEmployee
	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> employees = new ArrayList<>();
		String sql = "SELECT * FROM emp";

		try (Connection con = DBConnection.getConnection();
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(sql)) {

			while (rs.next()) {
				Employee emp = new Employee();
				emp.setId(rs.getInt("e_id"));
				emp.setName(rs.getString("e_name"));
				emp.setSal(rs.getDouble("e_sal"));
				emp.setAddress(rs.getString("e_address"));
				employees.add(emp);
			}
		} catch (SQLException e1) {
			e1.printStackTrace();
		}	
		return employees;
	}
}