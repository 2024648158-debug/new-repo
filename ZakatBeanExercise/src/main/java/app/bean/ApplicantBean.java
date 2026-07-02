package app.bean;

/*
 * Author: FES
 * March 2024
 */
import java.io.Serializable;

public class ApplicantBean implements Serializable{

	private static final long serialVersionUID = 1L;
	private int studentId; 
	private String name; 
	private double salary; 

	public ApplicantBean() {}
	
	//getter and setter

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}




	//method public String check()
	//Check if salary is less than 2000 and display message "You are eligible to apply Zakat"
	//Otherwise, display "Unfortunately, you are not eligible to apply Zakat"
	
	public String check() {
			if (this.salary<2000)
				return "You are eligible to apply Zakat";
			else
				return " Unfortunately, you are not eligible to apply Zakat";
	}


}