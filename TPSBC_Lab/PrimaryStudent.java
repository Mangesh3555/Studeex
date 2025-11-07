package TPSBC_Lab;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name="primary")
@PrimaryKeyJoinColumn
public class PrimaryStudent extends Student {
	@Column
	private String grade;

	public PrimaryStudent() {
		super();
	}

	public PrimaryStudent(String grade) {
		super();
		this.grade = grade;
	}

	public PrimaryStudent(int rollNo, String studName, Address perAddr, Date admissionDate, String grade) {
		super(rollNo, studName, perAddr, admissionDate);
		this.grade = grade;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	@Override
	public String toString() {
		return super.toString()+"PrimaryStudent [grade=" + grade + "]";
	}
	
	
	
}
