package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.auth.RegisterRequest;
import com.example.advjavaaltcheckpoint_3.entities.user.User;
import com.example.advjavaaltcheckpoint_3.enums.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", imports = {
        Role.class
})
public interface UserMapper {
    User registerRequestToEntity(RegisterRequest request);
}