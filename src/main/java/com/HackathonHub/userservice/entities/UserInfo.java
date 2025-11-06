package com.HackathonHub.userservice.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "users")
public class UserInfo
{

//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Long id;

    @Id
    @JsonProperty("user_id")
    @NonNull
    private String userId;

    @JsonProperty("username")
    @NonNull
    private String username;

    @JsonProperty("first_name")
    @NonNull
    private String firstName;

    @JsonProperty("last_name")
    @NonNull
    private String lastName;

    @JsonProperty("phone_number")
    @NonNull
    private Long phoneNumber;

    @JsonProperty("email")
    @NonNull
    private String email;

    @JsonProperty("skills")
    @NonNull
    private List<String> skills;

    @JsonProperty("interests")
    @NonNull
    private List<String> interests;

    @JsonProperty("experience_level")
    @NonNull
    private String experienceLevel; // BEGINNER, INTERMEDIATE, ADVANCED, EXPERT

    @JsonProperty("preferred_roles")
    @NonNull
    private List<String> preferredRoles;

    @JsonProperty("city")
    private String city;

    @JsonProperty("state")
    private String state;

    @JsonProperty("country")
    private String country;

    @JsonProperty("timezone")
    private String timezone;

    @JsonProperty("languages")
    private List<String> languages;

    @JsonProperty("github_url")
    private String githubUrl;

    @JsonProperty("linkedin_url")
    private String linkedinUrl;

    @JsonProperty("bio")
    private String bio;

    @JsonProperty("previous_hackathons")
    private List<String> previousHackathons;

}