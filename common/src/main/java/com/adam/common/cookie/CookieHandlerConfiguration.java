package com.adam.common.cookie;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration public class CookieHandlerConfiguration {
    @Bean public CookieHandler cookieHandler(
            @Value("${TKN_EXP}") Long tokenExpirationMs
    ) { return new CookieHandlerImpl(tokenExpirationMs); }
}
