package com.example.mentorias_3.domain;

import com.example.mentorias_3.events.UserRegisterEvent;
import com.example.mentorias_3.exceptions.UserDataInvalidException;
import com.example.mentorias_3.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public User save(User user) {
        if( user.getName().isEmpty() || user.getEmail().isEmpty()){// Validación de datos obligatorios
            throw new UserDataInvalidException("Por favor amiguito ingresa algo correcto");
        }
        if(userRepository.findAll().iterator().hasNext()){
            for(User existingUser : userRepository.findAll()){
                if(existingUser.getEmail().equalsIgnoreCase(user.getEmail())){
                    throw new UserDataInvalidException("Ya existe un usuario con ese email");
                }
            }
        }
        User savedUser = userRepository.save(user);
        applicationEventPublisher.publishEvent(new UserRegisterEvent(savedUser.getId(),savedUser.getEmail()));
        return savedUser;

    }

    public Iterable<User> findAll(){return userRepository.findAll();}
}
