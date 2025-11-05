package jsp.project;


	import java.util.Scanner;

	public class Driver {
	    public static void main(String[] args) {
	        Scanner scan = new Scanner(System.in);

	        // upcasting – achieve abstraction using interface
	        EmployeeInterface empInterface = new EmployeeImplementation();

	        while (true) {
	            System.out.println("===== Welcome to Employee Database Management =====");
	            System.out.println("1. Insert");
	            System.out.println("2. Update");
	            System.out.println("3. Delete");
	            System.out.println("4. Find Single Employee");
	            System.out.println("5. Fetch All");
	            System.out.println("6. Exit");
	            System.out.println("7. Create Table");
	            System.out.print("Enter your choice: ");
	            
	            int choice = scan.nextInt();

	            switch (choice) {
	                case 1:
	                    // Insert operation
	                    empInterface.insertEmployee();
	                    System.out.println("✅ Employee Data Stored Successfully!\n");
	                    break;

	                case 2:
	                    // Update operation
	                	 //  empInterface.updateEmployee();
	                	System.out.println("a.update name \n b.update email \n c. update salary");
	                	System.out.println(" enter choice ");
	                char option=	scan.next().charAt(0);
	                    switch (option) {
						case 'a':
							empInterface.updateName();
							System.out.println("✅ Employee Data Updated Successfully!\n");
							
							
							break;
						case 'b' : 
							empInterface.updateEmail();
							System.out.println("✅ Employee Data Updated Successfully!\n");
							
							break;
						case 'c' : 
							empInterface.updateSalary();
							System.out.println("✅ Employee Data Updated Successfully!\n");
							
							break;
							

						default: System.err.println("invalid input");
							break;
						}
	                	
	                   // System.out.println("✅ Employee Data Updated Successfully!\n");
	                    break;

	                case 3:
	                    // Delete operation
	                    empInterface.deleteEmployee();
	                    System.out.println("✅ Employee Data Deleted Successfully!\n");
	                    break;

	                case 4:
	                    // Find single employee
	                    empInterface.findSingleEmployee();
	                    break;

	                case 5:
	                    // Fetch all
	                   empInterface.fetchAll();
	                    break;

	                case 6:
	                    System.out.println("👋 Thank you! Exiting the application.");
	                    System.exit(0);
	                    break;

	                case 7:
	                    // Create table
	                    empInterface.createTable();
	                    System.out.println("✅ Table Created Successfully!\n");
	                    break;

	                default:
	                    System.out.println("⚠️ Invalid choice. Please try again.\n");
	            }
	        }
	    }
	}


