package com.hercules.userService.service;

import com.hercules.userService.dto.UserDto;
import com.hercules.userService.entity.User;
import com.hercules.userService.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserDto createdUser(UserDto userdto) {

        final User createdUser = User.builder()
                .name(userdto.getName())
                .surname(userdto.getSurname())
                .email(userdto.getEmail())
                .address(userdto.getAddress())
                .alerting(userdto.isAlerting())
                .energyAlertingThreshold(userdto.getEnergyAlertingThreshold())
                .build();

        User savedUser = userRepository.save(createdUser);

        return toDto(savedUser);
    }

    private UserDto toDto(User user){
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .email(user.getEmail())
                .address(user.getAddress())
                .alerting(user.isAlerting())
                .energyAlertingThreshold(user.getEnergyAlertingThreshold())
                .build();
    }

    public UserDto getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }

    public void updateUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Not Found"));

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setEmail(userDto.getEmail());
        user.setAddress(userDto.getAddress());
        user.setAlerting(userDto.isAlerting());
        user.setEnergyAlertingThreshold(userDto.getEnergyAlertingThreshold());

        userRepository.save(user);
    }

    public void deleteUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Not Found"));
        userRepository.delete(user);
    }

}
