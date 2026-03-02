package com.javaproject.journal.app.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class JavaMailSenderTest {

    @Autowired
    private EmailService emailService;

    @Test
    void emailSenderTest(){
            emailService.sendEmail("waqasghori467@gmail.com","testing form java","hello kessay hoo");
}

}
