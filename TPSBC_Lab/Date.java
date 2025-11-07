package TPSBC_Lab;

import javax.persistence.Embeddable;

@Embeddable
public class Date {

	private int dd,mm,yy;
	
	public Date() {
		super();
	}
	Date(int dd, int mm, int yy)
	{
		this.dd=dd;
		this.mm=mm;
		this.yy=yy;
	}
	public String toString()
	{
		return dd+"/"+mm+"/"+yy;
	}


}
