package com.HackathonHub.userservice.deserializer;

import com.HackathonHub.userservice.entities.UserInfoDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Deserializer;

import java.io.IOException;
import java.util.Map;

public class UserInfoDeserializer implements Deserializer<UserInfoDto> {


    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
        Deserializer.super.configure(configs, isKey);
    }

    @Override
    public UserInfoDto deserialize(String arg0, byte[] arg1) {
        ObjectMapper objectMapper  = new ObjectMapper();
        UserInfoDto userInfoDto = null;
        try{
            userInfoDto = objectMapper.readValue(arg1, UserInfoDto.class);
        }catch (Exception e){
            e.printStackTrace();
            System.out.println("Can't Deserialize");;
        }
        return userInfoDto;
    }

    @Override
    public void close() {
        Deserializer.super.close();
    }
}
