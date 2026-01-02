package com.jamshoucode.auth;

public record AuthenticationRequest(
        String username,
        String password
) {
}
