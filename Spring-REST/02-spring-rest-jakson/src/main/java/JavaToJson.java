import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JavaToJson {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
		Product product = new Product();
		product.setPid(00211);
		product.setpName("LG Mobile");
		product.setManufactureDate("ABC Org");
		
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.writeValue(new File("ProductData.json"), product);
		
		System.out.println("Java to Json completed ");
	}
}
