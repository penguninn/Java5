package com.daipc.assignment.dto.res;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProfileResponse {

    private String displayName;

    private String username;

    private String email;
}
