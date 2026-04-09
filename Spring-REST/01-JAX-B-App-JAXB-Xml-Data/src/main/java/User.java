import java.util.Objects;

import jakarta.xml.bind.annotation.XmlRootElement;


@XmlRootElement
public class User {
	
	private Integer uid;
	private String uName;
	private String gender;
	private Double billAmount;
	public Integer getUid() {
		return uid;
	}
	
	// setters & getters
	// hashCode & equals
	// toString
	
	
	
	public void setUid(Integer uid) {
		this.uid = uid;
	}
	public String getuName() {
		return uName;
	}
	public void setuName(String uName) {
		this.uName = uName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Double getBillAmount() {
		return billAmount;
	}
	public void setBillAmount(Double billAmount) {
		this.billAmount = billAmount;
	}
	@Override
	public int hashCode() {
		return Objects.hash(billAmount, gender, uName, uid);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(billAmount, other.billAmount) && Objects.equals(gender, other.gender)
				&& Objects.equals(uName, other.uName) && Objects.equals(uid, other.uid);
	}
	@Override
	public String toString() {
		return "User [uid=" + uid + ", uName=" + uName + ", gender=" + gender + ", billAmount=" + billAmount + "]";
	}
	
	

}
