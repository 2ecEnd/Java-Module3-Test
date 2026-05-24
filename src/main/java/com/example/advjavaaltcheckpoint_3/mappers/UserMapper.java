package com.example.advjavaaltcheckpoint_3.mappers;

import com.example.advjavaaltcheckpoint_3.dto.auth.RegisterRequest;
import com.example.advjavaaltcheckpoint_3.entities.User;
import com.example.advjavaaltcheckpoint_3.enums.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Qualifier;

@Mapper(componentModel = "spring", imports = {
        Role.class
})
public interface UserMapper {
    User registerRequestToEntity(RegisterRequest request);
}