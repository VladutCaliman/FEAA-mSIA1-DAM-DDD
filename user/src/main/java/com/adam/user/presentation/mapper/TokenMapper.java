package com.adam.user.presentation.mapper;

import com.adam.common.security.TokenData;
import com.adam.user.domain.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TokenMapper {
    public TokenData toData(Account account);
}
