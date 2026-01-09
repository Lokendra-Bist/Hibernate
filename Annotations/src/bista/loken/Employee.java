package bista.loken;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "Employee") //DB table name
public class Employee {
	@Id
	@Column(name = "emp_no") //DB column name
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_generator")
	@SequenceGenerator(name = "emp_generator", sequenceName = "myseq1", allocationSize = 1)
	private int empNo;
	
	@Column(name="emp_name") 
	private String empName;
	
	@Column(name="emp_sal") 
	private double empSal;
	
	public int getEmpNo() {
		return empNo;
	}
	public void setEmpNo(int empNo) {
		this.empNo = empNo;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public double getEmpSal() {
		return empSal;
	}
	public void setEmpSal(double empSal) {
		this.empSal = empSal;
	}
}
