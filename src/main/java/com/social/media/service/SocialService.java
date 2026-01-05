package com.social.media.service;

import com.social.media.models.SocialUser;
import com.social.media.repository.SocialUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SocialService {

    @Autowired
    SocialUserRepository socialUserRepository;

    public List<SocialUser> getAllUsers() {
        return socialUserRepository.findAll();
    }

    public SocialUser saveUser(SocialUser socialUser) {

        if (socialUser.getSocialProfile() != null) {
            socialUser.setSocialProfile(socialUser.getSocialProfile());
        }

        return socialUserRepository.save(socialUser);
    }

    public void deleteUser(Long userId) {
        SocialUser socialUser =socialUserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User Not Found"));
        socialUserRepository.delete(socialUser);
    }
}
