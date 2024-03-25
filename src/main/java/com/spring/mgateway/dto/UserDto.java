package com.spring.mgateway.dto;



import java.util.HashMap;
import java.util.Map;

public record UserDto(String username, Map<String, Object> claims) {
   public static final UserDto ANONYMOUS = new UserDto("", new HashMap<>());
}
