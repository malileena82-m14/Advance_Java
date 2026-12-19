/*Assignment 11: Display Employees Assigned to Projects
Tables: employees, employee_projects, projects
Description: Retrieve the names of employees, the projects they are working on, and the number of hours they have worked on each project.
Expected behavior:
Join all three tables using their related IDs.
Display employee name, project name, hours worked, and assigned date.
Filter records based on a project ID entered by the user.
*/

package org.jdbcs;
import java.util.*;
import java.sql.*;
public class Q11DisplayEmployee {

	public static void main(String[] args) throws Exception {
		com.mysql.cj.jdbc.Driver d = new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/march26","root","root");
		if(conn!=null)
		{
			System.out.println("Database is Connected");
			Scanner xyz = new Scanner(System.in);
			System.out.println("Enter Project Id");
			int pid = xyz.nextInt();
			
			PreparedStatement stmt = conn.prepareStatement("select employee_name,project_name,hours_worked,assigned_date from ");
		}
	}

}