package com.foodian.foodianapi.controller.login.service;

import com.foodian.foodianapi.controller.login.dto.KakaoTokenResponse;
import com.foodian.foodianapi.controller.login.dto.KakaoUserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class KakaoLoginService {
    private final RestTemplate restTemplate;

    @Value("${app.kakao.client-id}")
    private String clientId;

    @Value("${app.kakao.client-secret:}")
    private String clientSecret;

    @Value("${app.kakao.redirect-uri}")
    private String redirectUri;

    @Value("${app.kakao.token-uri}")
    private String tokenUri;

    @Value("${app.kakao.userinfo-uri}")
    private String userinfoUri;

    public KakaoTokenResponse exchangeCodeForToken(String code) {
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "authorization_code");
        form.add("client_id", clientId);
        form.add("client_secret", clientSecret);
        form.add("redirect_uri", redirectUri);
        form.add("code", code);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);

        try {
            ResponseEntity<KakaoTokenResponse> resp = restTemplate.exchange(
                tokenUri,
                HttpMethod.POST,
                entity,
                KakaoTokenResponse.class
            );
            return resp.getBody();
        } catch (HttpStatusCodeException e) {
            throw new RuntimeException("Kakao token request failed: " + e.getResponseBodyAsString(), e);
        }
    }

    public KakaoUserResponse getUserInfo(String accessToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setAccept(MediaType.parseMediaTypes("application/json"));

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<KakaoUserResponse> resp = restTemplate.exchange(
                userinfoUri,
                HttpMethod.GET,
                entity,
                KakaoUserResponse.class
            );
            return resp.getBody();
        } catch (HttpStatusCodeException e) {
            throw new RuntimeException("Kakao userinfo request failed: " + e.getResponseBodyAsString(), e);
        }
    }

}
