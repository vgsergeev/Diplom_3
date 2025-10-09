package ru.praktikum.utils;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)

public class UserPojo {

    private String email;
    private String password;
    private String name;
    private String accessToken;

}