package com.WorkNest.Client;

import java.util.Set;

import com.WorkNest.Enum.Role;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface UserClient {
     @GetMapping("api/users/{email}/roles")
     Set<Role> getRoles(@RequestParam("email") String email);
}