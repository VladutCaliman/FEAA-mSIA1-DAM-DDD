package com.adam.user.presentation.mapper;

import com.adam.user.application.command.*;
import com.adam.user.domain.enums.FieldType;
import com.adam.user.presentation.dto.request.auth.LoginInfoDTO;
import com.adam.user.presentation.dto.request.auth.RegisterInfoDTO;
import com.adam.user.presentation.dto.request.update.ChangeBioDTO;
import com.adam.user.presentation.dto.request.update.ChangeEmailDTO;
import com.adam.user.presentation.dto.request.update.ChangeNameDTO;
import com.adam.user.presentation.dto.request.update.ChangePasswordDTO;
import org.apache.hc.client5.http.impl.ZstdRuntime;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommandMapper extends TokenMapper {
    public RegisterUserCommand toCommand(RegisterInfoDTO frontendPayload);
    public LoginUserCommand toCommand(LoginInfoDTO frontendPayload);

    public ChangeFieldCommand toCommand(ChangeEmailDTO frontendPayload, String username, FieldType changeField);
    public ChangeFieldCommand toCommand(ChangePasswordDTO frontendPayload, String username, FieldType changeField);
    public ChangeFieldCommand toCommand(ChangeNameDTO frontendPayload, String username, FieldType changeField);
    public ChangeFieldCommand toCommand(ChangeBioDTO frontendPayload, String username, FieldType changeField);

    public ChangeFollowCommand toCommand(String username, String otherUsername);

    public SendOnlyUsernameCommand toCommand(String username);
}
