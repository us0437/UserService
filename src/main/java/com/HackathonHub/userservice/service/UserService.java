package com.HackathonHub.userservice.service;

import com.HackathonHub.userservice.entities.UserInfo;
import com.HackathonHub.userservice.entities.UserInfoDto;
import com.HackathonHub.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

@Service
@RequiredArgsConstructor
public class UserService {
    UserRepository userRepository;
    @Autowired
    UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserInfoDto createOrUpdateUser(UserInfoDto userInfoDto){
        UnaryOperator<UserInfo> updatingUser = users -> {

            return userRepository.save(userInfoDto.transformToUserInfo());
        };

        Supplier<UserInfo> createUser = () -> {
            return userRepository.save(userInfoDto.transformToUserInfo());
        };

        UserInfo user = userRepository.findByUserId(userInfoDto.getUserId())
                .map(updatingUser)
                .orElseGet(createUser);
        return new UserInfoDto(
                user.getUserId(),
                user.getUsername(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber(),
                user.getEmail(),
                user.getSkills(),
                user.getInterests(),
                user.getExperienceLevel(),
                user.getPreferredRoles(),
                user.getCity(),
                user.getState(),
                user.getCountry(),
                user.getTimezone(),
                user.getLanguages(),
                user.getGithubUrl(),
                user.getLinkedinUrl(),
                user.getBio(),
                user.getPreviousHackathons()
        );
    }

    public UserInfoDto getUser(UserInfoDto userInfoDto) throws Exception {
        Optional<UserInfo> userInfoOptional = userRepository.findByUserId(userInfoDto.getUserId());
        if(userInfoOptional.isEmpty()){
            throw new Exception("User Not Found");
        }
        UserInfo user =  userInfoOptional.get();
        return new UserInfoDto(
                user.getUserId(),
                user.getUsername(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber(),
                user.getEmail(),
                user.getSkills(),
                user.getInterests(),
                user.getExperienceLevel(),
                user.getPreferredRoles(),
                user.getCity(),
                user.getState(),
                user.getCountry(),
                user.getTimezone(),
                user.getLanguages(),
                user.getGithubUrl(),
                user.getLinkedinUrl(),
                user.getBio(),
                user.getPreviousHackathons()
        );
    }
}
