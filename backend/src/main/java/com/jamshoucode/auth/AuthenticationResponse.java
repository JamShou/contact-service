package com.jamshoucode.auth;

import com.jamshoucode.customer.CustomerDTO;

public record AuthenticationResponse (
        String token,
        CustomerDTO customerDTO){
}
