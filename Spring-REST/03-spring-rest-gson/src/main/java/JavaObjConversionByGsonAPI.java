

import com.google.gson.Gson;


public class JavaObjConversionByGsonAPI {
	public static void main(String[] args) throws Exception{
		
		// populate Student data
		Student student = new Student();
		student.setStudentId(2312);
		student.setStudentName("Nagarjuna B");
		student.setOrgName("ABCD co-Ed");
		
		// create GSON object
		Gson gson = new Gson();
		
		// convert java object to JSON 
		String jsonByGSON = gson.toJson(student);
		System.out.println(jsonByGSON);
		
		// convert JSON to java object
		Student studentObj = gson.fromJson(jsonByGSON ,Student.class);
		System.out.println(studentObj);
		
		
	}

}





