package com.dreamgames.backendengineeringcasestudy.controller;

import org.springframework.web.bind.annotation.RestController;
import com.dreamgames.backendengineeringcasestudy.dto.UserDto;
import com.dreamgames.backendengineeringcasestudy.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("api/user")
@Validated
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        UserDto userDto = userService.getUserById(id);
        if (userDto != null) {
            return ResponseEntity.ok(userDto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto> userDtos = userService.getAllUsers();
        return ResponseEntity.ok(userDtos);
    }
    
    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto body) {
        UserDto userDto = userService.createUser(body);
        return ResponseEntity.ok(userDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto body) {
        UserDto userDto = userService.updateUser(id, body);
        return ResponseEntity.ok(userDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/rank")
    public ResponseEntity<Integer> getUserRank(@RequestParam(value = "tournamentId") Long tournamentId, 
        @RequestParam(value = "userId") Long userId) {
        Integer result = userService.getUserRank(tournamentId, userId);
        if (result != -1) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().build();
    } 

    @GetMapping("/reward")
    public ResponseEntity<UserDto> claimReward(@RequestParam(value = "userId") Long userId) {
        UserDto result = userService.claimReward(userId);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/reward")
    public ResponseEntity<Void> createReward(@RequestParam(value = "userId") Long userId) {
        userService.createUserRewards(userId);;
        return ResponseEntity.ok().build();
    }
    
    
}
