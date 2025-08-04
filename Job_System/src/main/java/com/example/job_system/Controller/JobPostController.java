package com.example.job_system.Controller;

import com.example.job_system.ApiResponse.ApiResponse;
import com.example.job_system.Model.JobPost;
import com.example.job_system.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobPost")
@RequiredArgsConstructor
public class JobPostController {
    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobPost(){
        return ResponseEntity.status(200).body(jobPostService.getAllJobPost());
    }
    @PostMapping("/add")
    public ResponseEntity<?> addJobPost(@Valid @RequestBody JobPost jobPost , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        jobPostService.addJobPost(jobPost);
        return ResponseEntity.status(200).body(new ApiResponse("done"));
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<?> upJobPost (@PathVariable Integer id , @Valid @RequestBody JobPost jobPost , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean isUpdate = jobPostService.upJobPost(id, jobPost);
        if (isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer id ){
        Boolean deleteJobPost = jobPostService.deleteJobPost(id);
        if (deleteJobPost){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        } return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }

}
