package com.adam.common.mapper;

import com.adam.common.token.TokenData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Map;

@Mapper(componentModel = "spring")
public interface CommonTokenMapper {
    @Mapping(target = "id", source = "sub")
    public TokenData toTokenData(Map<String, Object> claims);

    default String map(Object value) {
        return value == null ? null : value.toString();
    }
}
