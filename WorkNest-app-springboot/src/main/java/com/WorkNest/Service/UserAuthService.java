package com.WorkNest.Service;


import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.WorkNest.DTO.AuthResponseDTO;
import com.WorkNest.DTO.ForgotPasswordRequestDTO;
import com.WorkNest.DTO.LoginRequestDTO;
import com.WorkNest.DTO.RegisterRequestDTO;
import com.WorkNest.DTO.ResetPasswordRequestDTO;
import com.WorkNest.Email.EmailService;
import com.WorkNest.Entity.UserAuth;
import com.WorkNest.Repository.UserAuthRespository;
import com.WorkNest.Security.JWTToken;
import com.WorkNest.Security.TokenBlockListService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class UserAuthService {
	
	@Autowired
	private UserAuthRespository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JWTToken jwt;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private TokenBlockListService tokenBlock;
	
	public String register(RegisterRequestDTO register) {
		
		
		Optional<UserAuth>existingEmail=userRepo.findByUserOfficialEmail(register.userOfficialEmail);
		if(existingEmail.isPresent()) {
			throw new RuntimeException("User already exist");
		}
		
		UserAuth user = new UserAuth();
		user.setUsername(register.userName);
		user.setUserOfficialEmail(register.userOfficialEmail);
		user.setPassword(passwordEncoder.encode(register.password));
		user.setRole(register.role);
		
		userRepo.save(user);
		
		
		return "Register Successful";
	}
	
	public AuthResponseDTO login(LoginRequestDTO login) {
		UserAuth user= userRepo.findByUserOfficialEmail(login.userOfficialEmail).orElseThrow(()-> new RuntimeException("User not found"));
		
		if(!passwordEncoder.matches(login.password, user.getPassword())) {
			throw new RuntimeException("Invalid credential");
		}
		String token=jwt.generateToken(user);
		return new AuthResponseDTO(token,"Loggedin Successful");
	}
	
	public void forgotPassword(ForgotPasswordRequestDTO forgotPassword) {
		UserAuth user= userRepo.findByUserOfficialEmail(forgotPassword.userOfficialEmail).orElseThrow(()-> new RuntimeException("User not found"));
		
		String token=UUID.randomUUID().toString();
		user.setResetToken(token);
		user.setResetTokenExpire(new Date(System.currentTimeMillis()+10*60*1000));
		
		userRepo.save(user);
		
		String resetLink="http://localhost:7777/auth/reset-password?token="+token;
		emailService.passwordMail(user.getUserOfficialEmail(), resetLink);
		System.out.println("Reset Token:"+token);
	}
	
	
	public void resetPassword(ResetPasswordRequestDTO resetPassword)  {
		UserAuth user= userRepo.findByResetToken(resetPassword.token).orElseThrow(()-> new RuntimeException("Invaid Token"));
		if(user.getResetTokenExpire()==null || user.getResetTokenExpire().before(new Date())) {
			throw new RuntimeException("Token got expired");
		}
		
		
		user.setPassword(passwordEncoder.encode(resetPassword.newPassword));
		user.setResetToken(null);
		user.setResetTokenExpire(null);
		
		
		userRepo.save(user);
	}
	
	public String loggedOut(HttpServletRequest request) {
		String header=request.getHeader("Authorization");
		String token= jwt.extractToken(header);
		
		if(token!=null) {
			tokenBlock.blockToken(token);
		}
		
		return "Logged out successfully";
		
	}
	
	
	
	

}
