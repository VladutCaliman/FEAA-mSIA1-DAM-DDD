package com.adam.user.application.usecase.base;

import com.adam.user.application.mapper.DomainMapper;
import com.adam.user.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

public abstract class DefaultUseCase<_RETURN, _COMMAND>  {
    @Autowired protected DomainMapper mapper;
    @Autowired protected UserRepository repository;
    @Autowired protected PasswordEncoder encoder;

    protected abstract _RETURN execute(_COMMAND userInformation);
}
