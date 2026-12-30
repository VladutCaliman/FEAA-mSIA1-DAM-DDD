package com.adam.post.application.command;

import java.util.UUID;

public record RetrievePostsCommand(
        String username
) { }
