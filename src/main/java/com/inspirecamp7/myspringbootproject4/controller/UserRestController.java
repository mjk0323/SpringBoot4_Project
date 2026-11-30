package com.inspirecamp7.myspringbootproject4.controller;

import com.inspirecamp7.myspringbootproject4.entity.UserEntity;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserRestController {
    private final UserRepository userRepository;

//    Constructor Injection
//    public UserRestController(UserRepository userRepository) {
//        System.out.println("UserRepository 구현 클래스 명 = "+userRepository.getClass().getName());
//        this.userRepository = userRepository;
//    }

    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
//        UserEntity savedUser = userRepository.save(user);
//        return savedUser;
        return userRepository.save(user);
    }

    @GetMapping
    public List<UserEntity> getUsers(){
//        List<UserEntity> userEntityList = userRepository.findAll();
//        return userEntityList;
        return userRepository.findAll();
    }

//  ID(PK)로 User 조회
    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id){
        Optional<UserEntity> optionalUser = userRepository.findById(id);
        // orElseThrow(Supplier) T get() : () -> T
        // X extends Throwable
        UserEntity user = optionalUser.orElseThrow(
                () -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND)
        );
        return user;

//        이렇게 한 줄로도 가능
//        return userRepository.findById(id)
//                .orElseThrow(()->new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{email}/")
    public UserEntity getUserByEmail(@PathVariable String email){
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }
}
