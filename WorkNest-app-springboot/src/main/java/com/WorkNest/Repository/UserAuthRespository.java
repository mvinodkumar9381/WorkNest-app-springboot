package com.WorkNest.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.WorkNest.Entity.UserAuth;

@Repository

public interface UserAuthRespository extends JpaRepository<UserAuth,Long>{

	Optional<UserAuth>findById(Long id);
	Optional<UserAuth>findByUserOfficialEmail(String userOfficialEmail);
	Optional<UserAuth>findByResetToken(String resetToken);


}
