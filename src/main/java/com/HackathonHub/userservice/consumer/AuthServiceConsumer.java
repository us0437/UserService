package com.HackathonHub.userservice.consumer;

import com.HackathonHub.userservice.entities.UserInfoDto;
import com.HackathonHub.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceConsumer {

    private UserService userService;
    @Autowired
    AuthServiceConsumer(UserService userService){
        this.userService = userService;
    }

    @KafkaListener(topics = "${spring.kafka.topic-json.name}")
    public void listen(UserInfoDto eventData){
        try{
            userService.createOrUpdateUser(eventData);

        }catch(Exception ex){
            ex.printStackTrace();
            System.out.println("AuthServiceConsumer: Exception is thrown while consuming kafka event");
        }
    }
}
