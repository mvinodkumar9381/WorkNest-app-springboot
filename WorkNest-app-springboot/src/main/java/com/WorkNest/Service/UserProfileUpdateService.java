package com.WorkNest.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.WorkNest.DTO.UserProfileUpdateDTO;
import com.WorkNest.Entity.UserProfileUpdate;
import com.WorkNest.Repository.UserProfileUpdateRepository;

@Service
public class UserProfileUpdateService {
	
	
	@Autowired
	private UserProfileUpdateRepository userProfileUpdateRepo;
	
	
	public UserProfileUpdateDTO updateUserProfile(UserProfileUpdateDTO updateProfile) {
		
		if(userProfileUpdateRepo.findByUserOfficialEmail(updateProfile.userOfficialEmail).isPresent()) {
			throw new RuntimeException("Profile already exist"+updateProfile.userOfficialEmail);
		}
		
		UserProfileUpdate profileUpdate=new UserProfileUpdate();
		
		profileUpdate.setUserName(updateProfile.userName);
		profileUpdate.setUserOfficialEmail(updateProfile.userOfficialEmail);
		profileUpdate.setDepartment(updateProfile.department);
		profileUpdate.setDesignation(updateProfile.designation);
		profileUpdate.setOrganozationName(updateProfile.organizationName);
		profileUpdate.setActive(true);
		
		userProfileUpdateRepo.save(profileUpdate);
		
		return toDTO(profileUpdate);
	}
	
	public List<UserProfileUpdateDTO>getAllProfile(){
		return userProfileUpdateRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public UserProfileUpdateDTO getProfileByUserEmail(String userOfficialEmail) {
		
		UserProfileUpdate userUpdate= userProfileUpdateRepo.findByUserOfficialEmail(userOfficialEmail).orElseThrow(()-> new RuntimeException("User not found"));
		return toDTO(userUpdate);
	}

	private UserProfileUpdateDTO toDTO(UserProfileUpdate profile) {
		
		UserProfileUpdateDTO dto = new UserProfileUpdateDTO();
		dto.setUserName(profile.getUserName());
		dto.setUserOfficialEmail(profile.getUserOfficialEmail());
		dto.setDepartment(profile.getDepartment());
		dto.setDesignation(profile.getDesignation());
		dto.setOrganizationName(profile.getOrganozationName());
		dto.setActive(profile.isActive());
		return dto;
		
	}
}
