package com.WorkNest.Controller;




import com.WorkNest.DTO.AuthResponseDTO;
import com.WorkNest.DTO.LoginRequestDTO;
import com.WorkNest.DTO.RegisterRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.WorkNest.Service.UserAuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class UserAuthController {
	
	@Autowired
    private UserAuthService userAuth;
	
	
	@PostMapping("/register")
	public ResponseEntity<String> register( @RequestBody RegisterRequestDTO resgister){
		return ResponseEntity.ok(userAuth.register(resgister));
	}
	
	@PostMapping("/login")
	public ResponseEntity<AuthResponseDTO>login(@RequestBody LoginRequestDTO login){
		
		return ResponseEntity.ok(userAuth.login(login));
	}
	
}

