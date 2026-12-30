package com.adam.user.presentation.mapper;

import com.adam.common.token.TokenData;
import com.adam.user.domain.Account;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TokenMapper {
    public TokenData toTokenData(Account account);
}
