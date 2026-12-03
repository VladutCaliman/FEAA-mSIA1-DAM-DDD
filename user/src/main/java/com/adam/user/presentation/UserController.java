package com.adam.user.presentation;

import com.adam.user.application.usecase.*;
import com.adam.user.domain.Account;
import com.adam.user.domain.TokenProvider;
import com.adam.user.domain.enums.AccountRole;
import com.adam.user.presentation.dto.request.*;
import com.adam.user.presentation.mapper.CommandMapper;
import com.adam.user.shared.exception.NotLoggedInException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.PATCH;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.naming.NoPermissionException;
import java.time.Duration;
import java.util.Map;

@RestController @RequestMapping("/user")
public class UserController {
    @Autowired private CommandMapper mapper;
    @Autowired private TokenProvider tokenizer;

    //region API Methods

    //region AUTH Endpoints
    @Autowired private RegisterUserUseCase registerUser;
    @PostMapping("/auth/register") public ResponseEntity<Void> register(
            @NotNull @Valid @RequestBody RegisterInfoDTO frontendAccountRegistrationInfo) {

        Account regiseredAccount = registerUser.execute(
                mapper.toCommand(frontendAccountRegistrationInfo)
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.SET_COOKIE,
                        createCookie(tokenizer.generateTokenFrom(regiseredAccount)))
                .body(null);
    }

    @Autowired private LoginUserUseCase loginUser;
    @PostMapping("/auth/login") public ResponseEntity<Void> login(
            @NotNull @Valid @RequestBody LoginInfoDTO frontendAccountLoginInfo) {

        Account retrievedAccount = loginUser.execute(
                mapper.toCommand(frontendAccountLoginInfo)
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE,
                        createCookie(tokenizer.generateTokenFrom(retrievedAccount)))
                .body(null);
    }

    @PostMapping("/auth/logout") public ResponseEntity<Void> logout() {

        ResponseCookie cookie = ResponseCookie.from("access-token", "")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();

        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE,
                        cookie.toString())
                .body(null);
    }
    //endregion

    //region ACCOUNT Endpoints
    @Autowired private ChangeEmailUseCase changeEmail;
    @PatchMapping("/account/email") public ResponseEntity<Void> changeEmail(HttpServletRequest request,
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
    @PatchMapping("/account/password") public ResponseEntity<Void> changePassword(HttpServletRequest request,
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

    //region PROFILE Endpoints
    @Autowired private ChangeUsernameUseCase changeUsername;
    @PatchMapping("/profile/username") public ResponseEntity<Void> changeUsername(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangeUsernameDTO frontendChangeInfo) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        changeUsername.execute(
                mapper.toCommand(
                        frontendChangeInfo,
                        claims.get("username").toString())
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }

    @Autowired private ChangeBioUseCase changeBio;
    @PatchMapping("/profile/bio") public ResponseEntity<Void> changeBio(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangeBioDTO frontendChangeInfo) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        changeBio.execute(
                mapper.toCommand(
                        frontendChangeInfo,
                        claims.get("username").toString())
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }
    //endregion

    //region MODERATOR Endpoints
    @Autowired private PromoteUserUseCase promoteUser;
    @PatchMapping("/promote/{username}") public ResponseEntity<Void> promote(HttpServletRequest request,
            @PathVariable String username) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        if(claims.get("role") != AccountRole.MODERATOR.toString())
            throw new RuntimeException("You cannot perform this operation");

        promoteUser.execute(
                mapper.toCommand(username)
        );

        //tabela de log uri??

        return ResponseEntity
                .status(HttpStatus.OK)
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