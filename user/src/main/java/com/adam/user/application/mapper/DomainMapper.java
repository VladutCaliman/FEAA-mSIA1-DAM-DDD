package com.adam.user.application.mapper;

import com.adam.user.application.command.RegisterUserCommand;
import com.adam.user.domain.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DomainMapper {
    @Mapping(target = "id", ignore = true)
    public Account toDomain(RegisterUserCommand userInformation);
}
