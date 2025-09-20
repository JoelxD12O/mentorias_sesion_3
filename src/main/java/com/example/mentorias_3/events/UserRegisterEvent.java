package com.example.mentorias_3.events;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserRegisterEvent {
    private long userId;
    private String email;
}
