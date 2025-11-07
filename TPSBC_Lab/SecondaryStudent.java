package TPSBC_Lab;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name="secondary")
@PrimaryKeyJoinColumn
public class SecondaryStudent extends Student {
	@Column
	private float percentage;

	public SecondaryStudent() {
		super();
	}

	public SecondaryStudent(float percentage) {
		super();
		this.percentage = percentage;
	}

	public SecondaryStudent(int rollNo, String studName, Address perAddr, Date admissionDate, float percentage) {
		super(rollNo, studName, perAddr, admissionDate);
		this.percentage = percentage;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float percentage) {
		this.percentage = percentage;
	}

	@Override
	public String toString() {
		return super.toString()+"SecondaryStudent [percentage=" + percentage + "]";
	}
	
	
}
