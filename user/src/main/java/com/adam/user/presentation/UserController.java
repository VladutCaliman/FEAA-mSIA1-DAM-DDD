package com.adam.user.presentation;

import com.adam.common.context.AdamContext;
import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.common.token.TokenData;
import com.adam.user.application.usecase.FollowUserUsecase;
import com.adam.user.application.usecase.UnfollowUserUsecase;
import com.adam.user.application.usecase.update.ChangeFieldUsecase;
import com.adam.user.application.usecase.auth.LoginUserUsecase;
import com.adam.user.application.usecase.auth.RegisterUserUsecase;
import com.adam.user.domain.Account;
import com.adam.user.domain.enums.FieldType;
import com.adam.user.presentation.dto.internal.ChangeFollowDTO;
import com.adam.user.presentation.dto.request.auth.LoginInfoDTO;
import com.adam.user.presentation.dto.request.auth.RegisterInfoDTO;
import com.adam.user.presentation.dto.request.update.ChangeBioDTO;
import com.adam.user.presentation.dto.request.update.ChangeEmailDTO;
import com.adam.user.presentation.dto.request.update.ChangeNameDTO;
import com.adam.user.presentation.dto.request.update.ChangePasswordDTO;
import com.adam.user.presentation.mapper.PresentationMapper;
import com.adam.user.presentation.mapper.TokenMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.function.BiFunction;
import java.util.function.Consumer;

@RequestMapping("/users/")
@RestController public final class UserController {
    @Autowired private AdamContext context;
    @Autowired private PresentationMapper mapper;
    @Autowired private TokenMapper tknMapper;

    @Autowired private RegisterUserUsecase registerUser;
    @PostMapping("register") public final ResponseEntity<Void> register(
            @NotNull @Valid @RequestBody RegisterInfoDTO payload) {

        Account registeredAccount = registerUser.execute(
                mapper.toCommand(payload));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header(HttpHeaders.SET_COOKIE,
                        context.compactToCookieString(tknMapper.toTokenData(registeredAccount)))
                .body(null);
    }

    @Autowired private LoginUserUsecase loginUser;
    @PostMapping("login") public final ResponseEntity<Void> login(
            @NotNull @Valid @RequestBody LoginInfoDTO payload) {

        Account retrievedAccount = loginUser.execute(
                mapper.toCommand(payload));

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .header(HttpHeaders.SET_COOKIE,
                        context.compactToCookieString(tknMapper.toTokenData(retrievedAccount)))
                .body(null);
    }

    @PostMapping("logout") public final ResponseEntity<Void> logout() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE,
                        context.nullCookieString())
                .body(null);
    }


    @PatchMapping("/account/email") public final  ResponseEntity<Void> changeEmail(HttpServletRequest request,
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

    @PatchMapping("/account/password") public final ResponseEntity<Void> changePassword(HttpServletRequest request,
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

    @PatchMapping("/profile/name") public final ResponseEntity<Void> changeProfileName(HttpServletRequest request,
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

    @PatchMapping("/profile/bio") public final ResponseEntity<Void> changeProfileName(HttpServletRequest request,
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


    @Autowired private FollowUserUsecase followUser;
    @PostMapping("/follow/{otherUsername}")
    public final ResponseEntity<Void> follow(HttpServletRequest request,
            @PathVariable String otherUsername) {

        TokenData authData = context.expendToTokenData(request);

        if(otherUsername.equals(authData.username()))
            throw new InvalidCredentialsException("Cannot follow yourself.");

        followUser.execute(
                mapper.toCommand(new ChangeFollowDTO(
                        authData.username(),
                        otherUsername
                ))
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(null);
    }

    @Autowired private UnfollowUserUsecase unfollowUser;
    @PostMapping("/unfollow/{otherUsername}") public final ResponseEntity<Void> unfollow(HttpServletRequest request,
            @PathVariable String otherUsername) {

        TokenData authData = context.expendToTokenData(request);

        if(otherUsername.equals(authData.username()))
            throw new InvalidCredentialsException("Cannot unfollow yourself.");

        unfollowUser.execute(
                mapper.toCommand(new ChangeFollowDTO(
                        authData.username(),
                        otherUsername
                ))
        );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(null);
    }


    //region Templated Helpers
    @Autowired private ChangeFieldUsecase changeField;
    private<_DTO, _COMMAND> ResponseEntity<Void> handleChangeField(HttpServletRequest request,
            _DTO frontendChangeInfo,
            Consumer<_COMMAND> useCase,
            BiFunction<_DTO, String, _COMMAND> mapper) {

        TokenData authData = context.expendToTokenData(request);

        useCase.accept(
                mapper.apply(
                        frontendChangeInfo,
                        authData.username())
        );

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(null);
    }
    //endregion
}
