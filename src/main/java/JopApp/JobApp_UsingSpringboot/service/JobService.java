package JopApp.JobApp_UsingSpringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import JopApp.JobApp_UsingSpringboot.Model.JobPost;
import JopApp.JobApp_UsingSpringboot.service.repository.JobRepo;

@Service
public class JobService {

	//know we need to create the two methods here
	//one method will save the job details inside the repository where we are going to create the arraylist.
	@Autowired
	private JobRepo repo;
	
	public void savedata(JobPost job) {
		repo.saveJobDetails(job);
	}
	
	public List<JobPost> getdetails(){
		List<JobPost> a1 = repo.getDetails();
		return a1;
	}
	
}
