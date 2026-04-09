import java.time.LocalDate;
import java.util.Objects;

public class Student {
	private Integer studentId;
	private String studentName;
	private String orgName;
	// setter & getter
	// hashCode & equal
	// toString
	
	public Integer getStudentId() {
		return studentId;
	}
	public void setStudentId(Integer studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getJoinedDate() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}
	@Override
	public int hashCode() {
		return Objects.hash(orgName, studentId, studentName);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(orgName, other.orgName) && Objects.equals(studentId, other.studentId)
				&& Objects.equals(studentName, other.studentName);
	}
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", orgName=" + orgName + "]";
	}
	
	

}
