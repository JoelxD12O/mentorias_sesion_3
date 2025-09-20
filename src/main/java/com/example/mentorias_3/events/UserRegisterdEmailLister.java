package com.example.mentorias_3.events;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
public class UserRegisterdEmailLister {

    @Autowired
    private JavaMailSender mailSender;

    @Async
    @TransactionalEventListener(phase= TransactionPhase.AFTER_COMMIT)
    public void handleUserRegistered(UserRegisterEvent event) {
        log.info("Listener ejecutado para el registro de usuario: " + event.getEmail());
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(event.getEmail());
            message.setSubject("Bienvenido a la plataforma");
            message.setText("Hola " + event.getEmail() + ", gracias por registrarte capibara!");
            mailSender.send(message);

            log.info("Email de bienvenida enviado a " + event.getEmail());
            log.info("correo enviado desde el hilo: " + Thread.currentThread().getName());
        } catch (Exception e) {
            log.error("Error al enviar el email de bienvenida a " + event.getEmail(), e);
        }
    }
}
