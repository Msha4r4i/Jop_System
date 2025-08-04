package com.example.job_system.Controller;

import com.example.job_system.ApiResponse.ApiResponse;
import com.example.job_system.Model.User;
import com.example.job_system.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUser (){
        return ResponseEntity.status(200).body(userService.getAllUser());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }
    @PostMapping("/up/{id}")
    public ResponseEntity<?> upUser (@PathVariable Integer id , @Valid @RequestBody User user , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean upUser = userService.upUser(id, user);
        if (upUser){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id ){
        Boolean deleteUser = userService.deleteUser(id);
        if (deleteUser){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
}
