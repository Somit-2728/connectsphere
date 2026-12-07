package com.scm.scm20.config;

import com.scm.scm20.entities.Providers;
import com.scm.scm20.entities.User;
import com.scm.scm20.helpers.AppConstants;
import com.scm.scm20.repositories.UserRepo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Component
public class OAuthAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private static final Logger logger = LoggerFactory.getLogger(OAuthAuthenticationSuccessHandler.class);

    @Autowired
    private UserRepo userRepo;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {

        logger.info("OAuthAuthenticationSuccessHandler");


        //identify the provider

        var oauth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        String authorizedClientRegistrationId = oauth2AuthenticationToken.getAuthorizedClientRegistrationId();
        logger.info( authorizedClientRegistrationId);


        var oauthUser=(DefaultOAuth2User) authentication.getPrincipal();
        oauthUser.getAttributes().forEach((key,value)->{
            logger.info(key+":"+value);
        });


        User user = new User();
        user.setUserId(UUID.randomUUID().toString());
        user.setRoleList(List.of(AppConstants.ROLE_USER));
        user.setEmailVerified(true);
        user.setEnabled(true);
        user.setPassword("dummy");


        if(authorizedClientRegistrationId.equalsIgnoreCase("google")){
            // google
            //google attributes

            user.setEmail(oauthUser.getAttribute("email") != null ? oauthUser.getAttribute("email").toString() : "");
            // Fixed compilation error: changed getAttributes("picture") to getAttribute("picture")
            user.setProfilePic(oauthUser.getAttribute("picture") != null ? oauthUser.getAttribute("picture").toString() : "");
            user.setName(oauthUser.getAttribute("name") != null ? oauthUser.getAttribute("name").toString() : "");
            user.setProviderUserId(oauthUser.getName());
            user.setProvider(Providers.GOOGLE);
            user.setAbout("This account is created by Google");
        }

        else if(authorizedClientRegistrationId.equalsIgnoreCase("github")){
            //github
            //github attributes

            // Fixed compilation error: changed getAttributes("email") to getAttribute("email")
            String email = oauthUser.getAttribute("email") !=null ?
                    oauthUser.getAttribute("email").toString() : oauthUser.getAttribute("login").toString()+"@gmail.com";
            String picture = oauthUser.getAttribute("avatar_url").toString();
            String name = oauthUser.getAttribute("login").toString();
            String providerUserId = oauthUser.getName();

            user.setEmail(email);
            user.setProfilePic(picture);
            user.setName(name);
            user.setProviderUserId(providerUserId);
            user.setProvider(Providers.GITHUB);
            user.setAbout("This account is created by GitHub");
        }

        else if(authorizedClientRegistrationId.equalsIgnoreCase("facebook")){

        }

        else{
            logger.info("OAuthAuthenticationSuccessHandler: Unknown Provider");
        }

        //save the user



        //facebook
        //facebook attributes

        //linkedin









        /*



        DefaultOAuth2User user = (DefaultOAuth2User) authentication.getPrincipal();

        logger.info(user.getName());

        user.getAttributes().forEach((key, value) -> {
            logger.info("{} => {}", key, value);
        });

        logger.info(user.getAuthorities().toString());

        // Save user data to database
        String email = user.getAttribute("email") != null ? user.getAttribute("email").toString() : user.getAttribute("login") + "@gmail.com";
        String name = user.getAttribute("name") != null ? user.getAttribute("name").toString() : user.getAttribute("login").toString();
        String picture = user.getAttribute("picture") != null ? user.getAttribute("picture").toString() : "";

        // Create user and save in database
        User user1 = new User();
        user1.setEmail(email);
        user1.setName(name);
        user1.setProfilePic(picture);
        user1.setPassword("password");
        user1.setUserId(UUID.randomUUID().toString());
        user1.setProvider(Providers.GOOGLE);
        user1.setEnabled(true);
        user1.setEmailVerified(true);
        user1.setProviderUserId(user.getName());
        user1.setRoleList(List.of(AppConstants.ROLE_USER));
        user1.setAbout("This account is created using Google.");

        User user2 = userRepo.findByEmail(email).orElse(null);

        if (user2 == null) {
            userRepo.save(user1);
            logger.info("User saved: " + email);
        }



         */
        User user2 = userRepo.findByEmail(user.getEmail()).orElse(null);

        if (user2 == null) {
            System.out.println("user saved" + user.getEmail());
            userRepo.save(user);
        }
        new DefaultRedirectStrategy().sendRedirect(request, response, "/user/profile");
    }
}