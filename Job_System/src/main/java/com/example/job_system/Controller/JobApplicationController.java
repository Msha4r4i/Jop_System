package com.example.job_system.Controller;

import com.example.job_system.ApiResponse.ApiResponse;
import com.example.job_system.Model.JobApplication;
import com.example.job_system.Service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/JobApplication")
@RequiredArgsConstructor
public class JobApplicationController {
    private final JobApplicationService jobApplicationService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobApplication(){
        return ResponseEntity.status(200).body(jobApplicationService.getAllJobApplication());
    }
    @PostMapping("/apply-for-job")  //10
    public ResponseEntity<?> addJobApplication (@Valid @RequestBody JobApplication jobApplication , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean isAdded = jobApplicationService.addJobApplication(jobApplication);
        if (isAdded){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("not found"));
    }
    @PutMapping("/up/{id}")
    public ResponseEntity<?> upJobApplication(@PathVariable Integer id , @Valid @RequestBody JobApplication jobApplication , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        Boolean isUpdate = jobApplicationService.upJobApplication(id, jobApplication);
        if (isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobApplication(@PathVariable Integer id){
        Boolean deleteJobApplication = jobApplicationService.deleteJobApplication(id);
        if (deleteJobApplication){
            return ResponseEntity.status(200).body(new ApiResponse("done"));
        } return ResponseEntity.status(400).body(new ApiResponse("id not found"));
    }

}
