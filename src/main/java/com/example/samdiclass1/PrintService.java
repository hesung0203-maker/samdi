package com.example.samdiclass1;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrintService {
    private final UserRepository userRepository;

    public String printHelloWorld() {
        User user = User.builder()
                .username("거북이")
                .password("Qwer1234!")
                .build();

        userRepository.save(user);

        return "Hello World!";
    }

    public void singup(CreateUserRequest request) {
        User user = User.builder()
                .username(request.username())
                .password(request.password())
                .build();
        userRepository.save(user);

    }

    //유저 전체 조회
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

}
