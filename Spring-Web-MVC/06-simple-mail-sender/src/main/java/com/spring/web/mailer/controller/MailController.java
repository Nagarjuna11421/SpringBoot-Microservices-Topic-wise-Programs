package com.spring.web.mailer.controller;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Controller
@ResponseBody
public class MailController {

	@Autowired
	private JavaMailSender javaMailSender;

	@GetMapping("/mail")
	public String sendMail() {

		// simple mail, only text msgs will be sent

		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		simpleMailMessage.setTo("naga.arjuna0809@gmail.com");
		simpleMailMessage.setSubject("Need Attention To Improve Your LifeStyle");
		simpleMailMessage.setText("Dear Nagajuna, \n \tWe are here to guide lifestyle to change your life. \nPlease be active and patience and practice or do any Exercise for 45 mins a day.\nRead 10 pages a book which change yor life.\nThanks a lot for time and attention.");

		javaMailSender.send(simpleMailMessage);

		return "Email sent successfully.";
	}
	
	
	@GetMapping("/email")
	public String sendMailWithAttachment() throws MessagingException {
		
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		
		MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
		mimeMessageHelper.setTo("naga.arjuna0809@gmail.com");
		mimeMessageHelper.setSubject("Need Attention To Improve Your LifeStyle");
		mimeMessageHelper.setText("Dear Nagajuna,\n\tPlease Change your life and Lifestyle. Please look into the below image to change your lifestyle and life.");
		mimeMessageHelper.addAttachment("Life Change Things", new File("C:\\Users\\hp\\Downloads\\just_follow_to_change_lifestyle.png"));
		
		javaMailSender.send(mimeMessage);
		System.out.println("Sent email successfully.");
		return "sent email successfully.";
	}

}
