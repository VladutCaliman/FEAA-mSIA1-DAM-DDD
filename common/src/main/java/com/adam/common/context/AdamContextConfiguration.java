package com.adam.common.context;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration public class AdamContextConfiguration {
    @Bean public AdamContext adamContext() {
        return new AdamContext();
    }
}
