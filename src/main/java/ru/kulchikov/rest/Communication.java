package ru.kulchikov.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import ru.kulchikov.rest.entity.User;

import java.util.List;

@Component
public class Communication {
    private final RestTemplate restTemplate;
    private final String URL = "http://94.198.50.185:7081/api/users";
    private String sessionId;

    @Autowired
    public Communication(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<User> getAllUsers() {
        ResponseEntity<List<User>> responseEntity =
                // отправляем request и получаем ответ в responseEntity
                restTemplate.exchange(URL, HttpMethod.GET,
                        null, new ParameterizedTypeReference<List<User>>() {
                        });

        sessionId = responseEntity.getHeaders().getFirst(HttpHeaders.SET_COOKIE);

        return responseEntity.getBody();
    }

    public String saveUser(User user) {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.COOKIE, sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<User> httpEntity = new HttpEntity<>(user, headers);
        ResponseEntity<String> response = restTemplate.exchange(URL,
                HttpMethod.POST, httpEntity, String.class);

        return response.getBody();
    }

    public String updateUser(User user) {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.COOKIE, sessionId);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<User> httpEntity = new HttpEntity<>(user, headers);
        ResponseEntity<String> responseEntity = restTemplate.exchange(URL,
                HttpMethod.PUT, httpEntity, String.class);

        return responseEntity.getBody();
    }

    public String deleteUser(Long id) {
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.COOKIE, sessionId);

        String deleteUrl = URL + "/" + id;
        HttpEntity<Void> httpEntity = new HttpEntity<>(headers);

        ResponseEntity<String> responseEntity = restTemplate.exchange(deleteUrl,
                HttpMethod.DELETE, httpEntity, String.class);

        return responseEntity.getBody();

    }
}
