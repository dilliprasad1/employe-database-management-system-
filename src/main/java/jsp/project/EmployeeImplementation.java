package jsp.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeImplementation implements EmployeeInterface {

	public void createTable() {
	//	Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);

			Statement statement = connection.createStatement();
			String query = "CREATE TABLE IF NOT EXISTS employee (" + "id INT PRIMARY KEY, " + "name VARCHAR(20), "
					+ "email VARCHAR(50), " + "salary DOUBLE)";
			statement.execute(query);

		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		} finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}

	@Override
	public void insertEmployee() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection= DriverManager.getConnection(url, user, password);
			
			String query = "INSERT INTO employee VALUES (?, ?, ?, ?)";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.print("Enter ID: ");
            int id = scan.nextInt();
            System.out.print("Enter Name: ");
            String name = scan.next();
            System.out.print("Enter Email: ");
            String email = scan.next();
            System.out.print("Enter Salary: ");
            double salary = scan.nextDouble();

            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, name);
            preparedStatement.setString(3, email);
            preparedStatement.setDouble(4, salary);

            preparedStatement.executeUpdate();
			
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
	}
	
	public void updateEmployee() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url, user, password);
			
			String query="UPDATE employee SET name = ? ,EMAIL =? WHERE Id = ?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.println("enter name ");
			String name =scan.next();
			System.out.println("enter email ");
			String email = scan.next();
			System.out.println("enter id to update ");
			int id = scan.nextInt();
			
			preparedStatement.setString(1, name);
			preparedStatement.setString(2, email);
			preparedStatement.setInt(3, id);
			preparedStatement.executeUpdate();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
	}
	
	
	public void deleteEmployee() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);
			String query = "DELETE FROM employee WHERE id = ?;";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			System.out.println("enter employee id to delete record");
			int id = scan.nextInt();
			
			
			preparedStatement.setInt(1, id);
			
			preparedStatement.executeUpdate();			
			
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
	}
	public void findSingleEmployee() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM employee WHERE Id = ? ";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			System.out.println("enter employe id to display the data");
			int id = scan.nextInt();
			preparedStatement.setInt(1, id);
			
			ResultSet rs = preparedStatement.executeQuery();
			
			 while (rs.next()) {
	                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
	                                   rs.getString(3) + " | " + rs.getDouble(4));
	            }
			 
			 
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}
	public void fetchAll() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(url, user, password);
			
			String query = "SELECT * FROM employee";
		//	PreparedStatement preparedStatement = connection.prepareStatement(query);
			
			Statement statement = connection.createStatement();
			
			
			ResultSet rs = statement.executeQuery(query);
			
			 while (rs.next()) {
	                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
	                                   rs.getString(3) + " | " + rs.getDouble(4));
	            }
			 
			 
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
			
				e.printStackTrace();
			}
		}
		
	}

	@Override
	public void updateName() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url, user, password);
			
			String query="UPDATE employee SET name = ? WHERE Id = ?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.println("enter name ");
			String name =scan.next();
		
			System.out.println("enter id to update ");
			int id = scan.nextInt();
			
			preparedStatement.setString(1, name);
		
			preparedStatement.setInt(2, id);
			preparedStatement.executeUpdate();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		
		
	}

	@Override
	public void updateEmail() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url, user, password);
			
			String query="UPDATE employee SET EMAIL =? WHERE Id = ?";
			PreparedStatement preparedStatement = connection.prepareStatement(query);

			System.out.println("enter email ");
			String email = scan.next();
			System.out.println("enter id to update ");
			int id = scan.nextInt();
			
		
			preparedStatement.setString(1, email);
			preparedStatement.setInt(2, id);
			preparedStatement.executeUpdate();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		
	}

	@Override
	public void updateSalary() {
		Scanner scan = new Scanner(System.in);

		String url = "jdbc:mysql://localhost:3306/jdbc_project";
		String user = "root";
		String password = "Root@123";

		Connection connection = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url, user, password);
			
			String query="UPDATE employee SET salary = ? WHERE Id =? ";
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			System.out.println("enter salary ");
			String salary =scan.next();
			
			System.out.println("enter id to update ");
			int id = scan.nextInt();
			
			preparedStatement.setString(1, salary);

			preparedStatement.setInt(2, id);
			preparedStatement.executeUpdate();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
	}
	

}
