package org.AnnotationModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("emp")
public class Employee {
	private int empId;
	private String empName;
	private int sal;
	
	
	public int getEmpId() {
		return empId;
	}
	@Value("1")
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	@Value("ABC")
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public int getSal() {
		return sal;
	}
	@Value("100000")
	public void setSal(int sal) {
		this.sal = sal;
	}
	public void show()
	{
		System.out.println(empId+"\t"+empName+"\t"+sal);
	}
}
