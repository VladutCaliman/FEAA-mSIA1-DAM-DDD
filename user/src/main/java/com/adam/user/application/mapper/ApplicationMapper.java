package com.adam.user.application.mapper;

import com.adam.user.application.command.auth.RegisterUserCommand;
import com.adam.user.domain.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {
    public Account toDomain(RegisterUserCommand command);
}
