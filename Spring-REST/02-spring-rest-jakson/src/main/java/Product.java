import java.time.LocalDate;
import java.util.Objects;

public class Product {
	private Integer pid;
	private String pName;
	private String manufacturedBy;
	//setter & getter
	// hashCode & equal
	//toString
	
	public Integer getPid() {
		return pid;
	}
	public void setPid(Integer pid) {
		this.pid = pid;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public String getManufactureDate() {
		return manufacturedBy;
	}
	public void setManufactureDate(String manufacturedBy) {
		this.manufacturedBy = manufacturedBy;
	}
	@Override
	public int hashCode() {
		return Objects.hash(manufacturedBy, pName, pid);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(manufacturedBy, other.manufacturedBy) && Objects.equals(pName, other.pName)
				&& Objects.equals(pid, other.pid);
	}
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pName=" + pName + ", manufacturedBy=" + manufacturedBy + "]";
	}
	
	

}
