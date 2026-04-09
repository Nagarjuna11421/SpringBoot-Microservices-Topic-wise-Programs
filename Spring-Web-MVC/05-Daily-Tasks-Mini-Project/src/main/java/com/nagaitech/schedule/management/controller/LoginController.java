package com.nagaitech.schedule.management.controller;

import java.security.NoSuchAlgorithmException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nagaitech.schedule.management.service.impl.StudentServiceImpl;
import com.nagaitech.schedule.management.vo.LoginVo;

@Controller
public class LoginController {
	
	@Autowired
	private StudentServiceImpl serviceImpl;

	@PostMapping("/home/student")
	public String validateLoagin(@ModelAttribute("login") LoginVo login, Model model) throws NoSuchAlgorithmException {
		
		boolean validateLogin = serviceImpl.validateLogin(login);
		if(validateLogin) {
			return "task";
		}
		model.addAttribute("error", "Invalid Email or Password");
		return "login";
	}
	
	 @GetMapping("/home/student")
	    public String studentHome() {
	        return "task";
	    }

}
