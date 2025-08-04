package com.example.job_system.Service;

import com.example.job_system.Model.JobApplication;
import com.example.job_system.Model.JobPost;
import com.example.job_system.Model.User;
import com.example.job_system.Repository.JobApplicationRepository;
import com.example.job_system.Repository.JobPostRepository;
import com.example.job_system.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;

    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public List<JobApplication> getAllJobApplication(){
        return jobApplicationRepository.findAll();
    }

    public Boolean addJobApplication(JobApplication jobApplication){
        User user = userRepository.getById(jobApplication.getUserId());
        JobPost jobPost = jobPostRepository.getById(jobApplication.getJobPostId());
        if (user == null ){
            return false;
        }
        if (jobPost == null){
            return false;
        }
        jobApplicationRepository.save(jobApplication);
        return true;
    }

    public Boolean upJobApplication(Integer id , JobApplication jobApplication){
        JobApplication oldJobApplication = jobApplicationRepository.getById(id);
        if (oldJobApplication == null ){
            return false;
        }
        oldJobApplication.setUserId(jobApplication.getUserId());
        oldJobApplication.setJobPostId(jobApplication.getJobPostId());
        jobApplicationRepository.save(oldJobApplication);
        return true;
    }
    public Boolean deleteJobApplication(Integer id){
        JobApplication jobApplication = jobApplicationRepository.getById(id);
        if (jobApplication == null ){
            return false;
        }
        jobApplicationRepository.delete(jobApplication);
        return true;
    }


}
