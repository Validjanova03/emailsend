package com.company.oauth2email.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MainController {

    // Bosh sahifa — Google bilan kirish uchun link
    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "message", "Google orqali kirish uchun quyidagi URL ga o'ting",
                "loginUrl", "/oauth2/authorization/google"
        );
    }

    // Google login muvaffaqiyatli bo'lgandan keyin redirect bo'ladigan sahifa
    @GetMapping("/success")
    public Map<String, Object> success(@AuthenticationPrincipal OAuth2User oAuth2User) {
        if (oAuth2User == null) {
            return Map.of("message", "Login qilinmagan");
        }

        return Map.of(
                "message", "Muvaffaqiyatli kirdingiz! Emailingizga xabar yuborildi.",
                "name",    oAuth2User.getAttribute("name") != null ? oAuth2User.getAttribute("name") : "",
                "email",   oAuth2User.getAttribute("email") != null ? oAuth2User.getAttribute("email") : "",
                "picture", oAuth2User.getAttribute("picture") != null ? oAuth2User.getAttribute("picture") : ""
        );
    }
}
