package com.adam.user.presentation.mapper;

import com.adam.user.application.command.ChangeFollowCommand;
import com.adam.user.application.command.auth.LoginUserCommand;
import com.adam.user.application.command.auth.RegisterUserCommand;
import com.adam.user.application.command.update.ChangeFieldCommand;
import com.adam.user.domain.enums.FieldType;
import com.adam.user.presentation.dto.internal.ChangeFollowDTO;
import com.adam.user.presentation.dto.request.auth.LoginInfoDTO;
import com.adam.user.presentation.dto.request.auth.RegisterInfoDTO;
import com.adam.user.presentation.dto.request.update.ChangeBioDTO;
import com.adam.user.presentation.dto.request.update.ChangeEmailDTO;
import com.adam.user.presentation.dto.request.update.ChangeNameDTO;
import com.adam.user.presentation.dto.request.update.ChangePasswordDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PresentationMapper {
    public RegisterUserCommand toCommand(RegisterInfoDTO payload);
    public LoginUserCommand toCommand(LoginInfoDTO payload);

    public ChangeFieldCommand toCommand(ChangeEmailDTO frontendPayload, String username, FieldType changeField);
    public ChangeFieldCommand toCommand(ChangePasswordDTO frontendPayload, String username, FieldType changeField);
    public ChangeFieldCommand toCommand(ChangeNameDTO frontendPayload, String username, FieldType changeField);
    public ChangeFieldCommand toCommand(ChangeBioDTO frontendPayload, String username, FieldType changeField);

    public ChangeFollowCommand toCommand(ChangeFollowDTO payload);
}
