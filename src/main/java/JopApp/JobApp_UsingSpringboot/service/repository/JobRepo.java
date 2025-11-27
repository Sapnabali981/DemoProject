package JopApp.JobApp_UsingSpringboot.service.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import JopApp.JobApp_UsingSpringboot.Model.JobPost;

@Repository
public class JobRepo {

	//here we are creating arraylist 
	//we are creating arraylist which will contain certain jobpost objects
	//this jobpost objects are basically in the form of list of array details
	//here I'm preloading certain job details inside the Arraylist.
	//okay I guess there is some issue with lombok only we will resolve it later.
	private ArrayList<JobPost> a1 = new ArrayList<>(Arrays.asList(
		    new JobPost(101, "Java Tester", "developer", 2, Arrays.asList("Java")),
		    new JobPost(102, "Python Tester", "developer", 2, Arrays.asList("Python")),
		    new JobPost(103, "Frontend Dev", "developer", 3, Arrays.asList("HTML", "CSS", "JS")),
		    new JobPost(104, "Full Stack Dev", "developer", 4, Arrays.asList("Java", "React", "SQL"))
		));
	  public void saveJobDetails(JobPost job) {
		  a1.add(job);
	  }
	
	  public List<JobPost> getDetails(){
		  return a1;
	  }
}
