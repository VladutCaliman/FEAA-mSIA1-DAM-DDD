package com.adam.post.application.usecase.base;

import com.adam.post.application.mapper.ApplicationMapper;
import com.adam.post.domain.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class DefaultUseCase<_RETURN, _COMMAND> {
    @Autowired protected ApplicationMapper mapper;
    @Autowired protected PostRepository repository;

    public abstract _RETURN execute(_COMMAND information);
}
