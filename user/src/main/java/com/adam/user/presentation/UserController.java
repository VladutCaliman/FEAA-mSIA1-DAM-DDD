package com.adam.user.presentation;

import com.adam.common.security.TokenProvider;
import com.adam.user.application.usecase.ChangeFieldUseCase;
import com.adam.user.application.usecase.FollowUserUseCase;
import com.adam.user.application.usecase.LoginUserUseCase;
import com.adam.user.application.usecase.RegisterUserUseCase;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.FieldType;
import com.adam.user.presentation.dto.request.auth.LoginInfoDTO;
import com.adam.user.presentation.dto.request.auth.RegisterInfoDTO;
import com.adam.user.presentation.dto.request.update.ChangeBioDTO;
import com.adam.user.presentation.dto.request.update.ChangeEmailDTO;
import com.adam.user.presentation.dto.request.update.ChangeNameDTO;
import com.adam.user.presentation.dto.request.update.ChangePasswordDTO;
import com.adam.user.presentation.mapper.CommandMapper;
import com.adam.user.presentation.mapper.TokenMapper;
import com.adam.user.shared.exception.InvalidCredentialsException;
import com.adam.user.shared.exception.NotLoggedInException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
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
import java.util.function.BiFunction;
import java.util.function.Consumer;

@RestController @RequestMapping("/user")
public class UserController {
    @Autowired private CommandMapper mapper;

    @Autowired private TokenMapper tokenMapper;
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
                        createCookie(tokenizer.generateTokenFrom(
                                tokenMapper.toData(regiseredAccount))))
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
                        createCookie(tokenizer.generateTokenFrom(
                                tokenMapper.toData(retrievedAccount))))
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

    //region ACCOUNT & PROFILE Endpoints
    @PatchMapping("/account/email") public ResponseEntity<Void> changeEmail(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangeEmailDTO frontendChangeInfo) {

        return handleChangeField(
                request,
                frontendChangeInfo,
                changeField::execute,
                (dto, username) -> mapper.toCommand(
                        dto,
                        username,
                        FieldType.EMAIL
                )
        );
    }

    @PatchMapping("/account/password") public ResponseEntity<Void> changePassword(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangePasswordDTO frontendChangeInfo) {

        return handleChangeField(
                request,
                frontendChangeInfo,
                changeField::execute,
                (dto, username) -> mapper.toCommand(
                        dto,
                        username,
                        FieldType.PASSWORD
                )
        );
    }

    @PatchMapping("/profile/name") public ResponseEntity<Void> changeProfileName(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangeNameDTO frontendChangeInfo) {

        return handleChangeField(
                request,
                frontendChangeInfo,
                changeField::execute,
                (dto, username) -> mapper.toCommand(
                        dto,
                        username,
                        FieldType.NAME
                )
        );
    }

    @PatchMapping("/profile/bio") public ResponseEntity<Void> changeProfileName(HttpServletRequest request,
            @NotNull @Valid @RequestBody ChangeBioDTO frontendChangeInfo) {

        return handleChangeField(
                request,
                frontendChangeInfo,
                changeField::execute,
                (dto, username) -> mapper.toCommand(
                        dto,
                        username,
                        FieldType.BIO
                )
        );
    }
    //endregion

    //region USE Endpoints
    @Autowired private FollowUserUseCase followUser;
    @PostMapping("follow/{toFollow}") public ResponseEntity<Void> follow(HttpServletRequest request,
        @PathVariable String toFollow) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        if(toFollow.equals(claims.get("username").toString()))
            throw new InvalidCredentialsException("Cannot befriend yourself.");

        followUser.execute(
                mapper.toCommand(
                        claims.get("username").toString(),
                        toFollow
                )
        );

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
        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("access-token".equals(cookie.getName()))
                    return tokenizer.extractClaimsFrom(cookie.getValue());
            }
        }
        throw new NotLoggedInException("Please log in to use this endpoint.");
    }
    //endregion

    //region Templated Helpers
    @Autowired private ChangeFieldUseCase changeField;
    private<_DTO, _COMMAND> ResponseEntity<Void> handleChangeField(HttpServletRequest request,
            _DTO frontendChangeInfo,
            Consumer<_COMMAND> useCase,
            BiFunction<_DTO, String, _COMMAND> mapper) {

        Map<String, Object> claims =
                extractClaimsFromCookie(request);

        useCase.accept(
                mapper.apply(
                        frontendChangeInfo,
                        claims.get("username").toString())
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }
    //endregion
}