package TPSBC_Lab;

import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

@Entity
@Table(name="Student_lab")
@Inheritance(strategy = InheritanceType.JOINED)
public class Student {
	@Id
	@Column
	private int rollNo;
	@Column
	private String studName;
	
	@Embedded
	private Address perAddr;
	
	@Embedded
	private Date admissionDate;

	public Student() {
		super();
	}

	public Student(int rollNo, String studName, Address perAddr, Date admissionDate) {
		super();
		this.rollNo = rollNo;
		this.studName = studName;
		this.perAddr = perAddr;
		this.admissionDate = admissionDate;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getStudName() {
		return studName;
	}

	public void setStudName(String studName) {
		this.studName = studName;
	}

	public Address getPerAddr() {
		return perAddr;
	}

	public void setPerAddr(Address perAddr) {
		this.perAddr = perAddr;
	}

	public Date getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
	}

	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", studName=" + studName + ", perAddr=" + perAddr + ", admissionDate="
				+ admissionDate + "]";
	}
	
}
