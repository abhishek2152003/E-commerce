package com.ecommerce.user.service.impl;

import com.ecommerce.user.dto.LoginRequestDto;
import com.ecommerce.user.dto.LoginResponseDto;
import com.ecommerce.user.dto.UserCreateRequestDto;
import com.ecommerce.user.dto.UserResponseDto;
import com.ecommerce.user.entity.User;
import com.ecommerce.user.exception.ResourcesAlreadyExistException;
import com.ecommerce.user.exception.ResourcesNotFoundException;
import com.ecommerce.user.mapper.AuthMapper;
import com.ecommerce.user.mapper.UserMapper;
import com.ecommerce.user.repository.UserRepository;
import com.ecommerce.user.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthMapper authMapper;

    @Override
    public UserResponseDto register(UserCreateRequestDto userCreateRequestDto) {
        if (userRepository.existsByEmail(userCreateRequestDto.getEmail())){
            throw new ResourcesAlreadyExistException("Email already register");
        }
        User user = userMapper.toEntity(userCreateRequestDto);
        User saved = userRepository.save(user);
        return userMapper.toDto(saved);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        User user = userRepository.findByEmail(loginRequestDto.getEmail()).orElseThrow(()-> new ResourcesNotFoundException("invaild credential"));
        boolean matches = passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword());
        if (!matches){
            throw new ResourcesNotFoundException("Invalid credential");
        }
        String token = jwtUtil.generateToken(user.getId(),user.getEmail(), user.getRole());
        return authMapper.toLoginResponseDto(user,token);
    }

    @Override
    public UserResponseDto getById(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new ResourcesNotFoundException("User Not Found "+id));
        return userMapper.toDto(user);
    }
}
