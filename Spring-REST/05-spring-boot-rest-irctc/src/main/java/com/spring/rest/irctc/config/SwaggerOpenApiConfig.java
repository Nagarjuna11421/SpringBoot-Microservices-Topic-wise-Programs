package com.spring.rest.irctc.config;

import org.springframework.context.annotation.Bean ;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;




@Configuration
public class SwaggerOpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ETrain Rest Controller")
                        .version("1.0.0")
                        .description("ETrainRestController is a rest controller class which provides services to book a trian ticket and get a train ticket. The provider application is Spring Boot 4.x service.")
                        .contact(new Contact()
                                .name("Nagarjuna B")
                                .email("naga.arjuna0809@gmail.com")));
    }
}
















// springfox swagger2 configuration
/*import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
*/
//@Configuration
//@EnableSwagger2
//public class SwaggerApiConfig {
//	
//	@Bean
//	public Docket configSwaggerApiDoc() {
//		
//		return new Docket(DocumentationType.SWAGGER_2)
//				.select()
//				.apis(RequestHandlerSelectors.basePackage("**/rest**"))
//				.paths(PathSelectors.any())
//				.build();
//	}

    
	

//}
