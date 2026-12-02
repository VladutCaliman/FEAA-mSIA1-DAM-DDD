package com.adam.user.presentation;

import com.adam.user.application.usecase.ChangeEmailUseCase;
import com.adam.user.application.usecase.ChangePasswordUseCase;
import com.adam.user.application.usecase.LoginUserUseCase;
import com.adam.user.application.usecase.RegisterUserUseCase;
import com.adam.user.domain.Account;
import com.adam.user.domain.TokenProvider;
import com.adam.user.presentation.dto.request.ChangeEmailDTO;
import com.adam.user.presentation.dto.request.ChangePasswordDTO;
import com.adam.user.presentation.dto.request.LoginInfoDTO;
import com.adam.user.presentation.dto.request.RegisterInfoDTO;
import com.adam.user.presentation.mapper.CommandMapper;
import com.adam.user.shared.exception.NotLoggedInException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;

@RestController @RequestMapping("/user")
public class UserController {
    @Autowired private CommandMapper mapper;
    @Autowired private TokenProvider tokenizer;

    //region API Methods

    //region REGISTRATION
    @Autowired private RegisterUserUseCase registerUser;
    @PostMapping("/auth/register") public ResponseEntity<Void> register(HttpServletResponse response,
            @NotNull @Valid @RequestBody RegisterInfoDTO frontendAccountRegistrationInfo) {

        Account regiseredAccount = registerUser.execute(
                mapper.toCommand(frontendAccountRegistrationInfo)
        );

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                createCookie(tokenizer.generateTokenFrom(regiseredAccount))
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(null);
    }

    @Autowired private LoginUserUseCase loginUser;
    @PostMapping("/auth/login") public ResponseEntity<Void> login(HttpServletResponse response,
            @NotNull @Valid @RequestBody LoginInfoDTO frontendAccountLoginInfo) {

        Account retrievedAccount = loginUser.execute(
                mapper.toCommand(frontendAccountLoginInfo)
        );

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                createCookie(tokenizer.generateTokenFrom(retrievedAccount))
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(null);
    }
    //endregion

    //region UPDATE
    @Autowired private ChangeEmailUseCase changeEmail;
    @PatchMapping("/me/email") public ResponseEntity<Void> changeEmail(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangeEmailDTO frontendChangeInfo) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        changeEmail.execute(
                mapper.toCommand(
                        frontendChangeInfo,
                        claims.get("username").toString())
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }

    @Autowired private ChangePasswordUseCase changePassword;
    @PatchMapping("/me/password") public ResponseEntity<Void> changePassword(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangePasswordDTO frontendChangeInfo) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        changePassword.execute(
                mapper.toCommand(
                        frontendChangeInfo,
                        claims.get("username").toString())
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }
    //endregion

    //endregion

    //region Non-API Methods
    @Value("${TKN_EXP}") private Long tokenExpirationMs;

    private String createCookie(String jwtoken) {

        ResponseCookie cookie = ResponseCookie
                .from("access-token", jwtoken)
                .httpOnly(true)
                .secure(true)
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofMillis(tokenExpirationMs))
                .build();

        return cookie.toString();
    }

    private Map<String, Object> extractClaimsFromCookie(HttpServletRequest request) {
        for(Cookie cookie: request.getCookies()) {
            if(cookie.getName().equals("access-token")) {
                return tokenizer.extractClaimsFrom(cookie.getValue());
            }
        }
        throw new NotLoggedInException("Please log in to use this endpoint.");
    }
    //endregion
}