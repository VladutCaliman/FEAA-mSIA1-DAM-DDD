package com.adam.user.presentation.mapper;

import com.adam.user.application.command.*;
import com.adam.user.presentation.dto.request.*;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommandMapper {
    public RegisterUserCommand toCommand(RegisterInfoDTO frontendPayload);
    public LoginUserCommand toCommand(LoginInfoDTO frontendPayload);
}
