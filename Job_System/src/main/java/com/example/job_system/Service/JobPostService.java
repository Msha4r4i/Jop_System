package com.example.job_system.Service;

import com.example.job_system.Model.JobPost;
import com.example.job_system.Repository.JobPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {
    private final JobPostRepository jobPostRepository;

    public List<JobPost> getAllJobPost(){
        return jobPostRepository.findAll();
    }
    public void addJobPost(JobPost jobPost){
        jobPostRepository.save(jobPost);
    }
    public Boolean upJobPost(Integer id , JobPost jobPost){
        JobPost oldJobPost = jobPostRepository.getById(id);
        if (oldJobPost == null){
            return false;
        }
        oldJobPost.setSalary(jobPost.getSalary());
        oldJobPost.setTitle(jobPost.getTitle());
        oldJobPost.setLocation(jobPost.getLocation());
        oldJobPost.setDescription(jobPost.getDescription());
        oldJobPost.setPostingDate(jobPost.getPostingDate());
        jobPostRepository.save(oldJobPost);
        return true;
    }
    public Boolean deleteJobPost(Integer id){
        JobPost jobPost = jobPostRepository.getById(id);
        if (jobPost == null){
            return false;
        }
        jobPostRepository.delete(jobPost);
        return true;
    }
}
