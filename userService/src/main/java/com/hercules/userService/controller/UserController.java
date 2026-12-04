package com.hercules.userService.controller;

import com.hercules.userService.dto.UserDto;
import com.hercules.userService.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userdto){
        UserDto created = userService.createdUser(userdto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public  ResponseEntity<UserDto> getUserById(@PathVariable Long id){
        UserDto userDto = userService.getUserById(id);
        if(userDto == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(userDto);
    }

    @PutMapping
    public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UserDto userDto){
        try{
            userService.updateUser(id,userDto);
            return  ResponseEntity.ok("User updated successfully");
        }catch(IllegalArgumentException e){
            return new ResponseEntity<>("User Not Found",HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
      try{
          userService.deleteUserById(id);
          return ResponseEntity.noContent().build();
      }catch (IllegalArgumentException e){
          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
      }
    }

}
