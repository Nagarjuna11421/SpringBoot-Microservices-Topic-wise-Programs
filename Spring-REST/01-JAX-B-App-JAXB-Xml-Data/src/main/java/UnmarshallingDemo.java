import java.io.File;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

public class UnmarshallingDemo {
	
	public static void main(String[] args) throws JAXBException {
		
		JAXBContext context = JAXBContext.newInstance(User.class);
		Unmarshaller unmarshaller = context.createUnmarshaller();
		User user = (User) unmarshaller.unmarshal(new File("User.xml"));
		
		System.out.println(user);
	}
}
