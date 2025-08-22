package com.daipc.assignment.dto.req;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AccountRegisterDto {

    private String displayName;

    private String username;

    private String email;

    private String password;

    private String confirmPassword;

}
