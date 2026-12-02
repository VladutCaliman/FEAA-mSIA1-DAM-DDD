package com.adam.user.presentation.mapper;

import com.adam.user.application.command.ChangeEmailCommand;
import com.adam.user.application.command.ChangePasswordCommand;
import com.adam.user.application.command.LoginUserCommand;
import com.adam.user.application.command.RegisterUserCommand;
import com.adam.user.presentation.dto.request.ChangeEmailDTO;
import com.adam.user.presentation.dto.request.ChangePasswordDTO;
import com.adam.user.presentation.dto.request.LoginInfoDTO;
import com.adam.user.presentation.dto.request.RegisterInfoDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommandMapper {
    public RegisterUserCommand toCommand(RegisterInfoDTO frontendPayload);
    public LoginUserCommand toCommand(LoginInfoDTO frontendPayload);
    public ChangeEmailCommand toCommand(ChangeEmailDTO frontendPayload, String username);
    public ChangePasswordCommand toCommand(ChangePasswordDTO frontendPayload, String username);
}
