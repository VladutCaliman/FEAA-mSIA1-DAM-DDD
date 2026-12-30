package com.adam.common.context;

import com.adam.common.cookie.CookieHandler;
import com.adam.common.mapper.CommonTokenMapper;
import com.adam.common.token.TokenData;
import com.adam.common.token.TokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//component is also singleton
@Component public final class AdamContext {
    @Autowired private CookieHandler cookieHandler;
    @Autowired private TokenProvider tokenProvider;
    @Autowired private CommonTokenMapper mapper;

    public final String nullCookieString() {
        return cookieHandler.nullCookieString();
    }

    public final String compactToCookieString(TokenData compactable) {
        return cookieHandler.createCookieString(
                tokenProvider.generateTokenFrom(compactable)
        );
    }

    public final TokenData expendToTokenData(HttpServletRequest request) {
        return mapper.toTokenData(
                tokenProvider.extractDataFrom(
                    cookieHandler.extractCookieString(request)));
    }
}
