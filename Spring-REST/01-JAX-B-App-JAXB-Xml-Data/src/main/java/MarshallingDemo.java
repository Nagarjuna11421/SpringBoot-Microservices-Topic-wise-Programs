import java.io.File;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;


public class MarshallingDemo {

	public static void main(String[] args) throws JAXBException {
		
		User user = new User();
		user.setUid(101);
		user.setuName("Nagarjuna");
		user.setGender("Male");
		user.setBillAmount(10000.00);
		
		JAXBContext context = JAXBContext.newInstance(User.class);
		Marshaller marshaller = context.createMarshaller();
		marshaller.marshal(user, new File("User.xml"));
		
		System.out.println("Java object marshalled successfully.");
	}
}
