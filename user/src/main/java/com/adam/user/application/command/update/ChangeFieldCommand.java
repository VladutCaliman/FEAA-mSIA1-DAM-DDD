package com.adam.user.application.command.update;

import com.adam.user.domain.enums.FieldType;

public record ChangeFieldCommand(
        String field,
        String username,
        FieldType changeField
) { }
