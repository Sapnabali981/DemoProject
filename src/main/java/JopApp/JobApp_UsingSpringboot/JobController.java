package JopApp.JobApp_UsingSpringboot;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import JopApp.JobApp_UsingSpringboot.Model.JobPost;
import JopApp.JobApp_UsingSpringboot.service.JobService;

@Controller
public class JobController {

	@Autowired
	private JobService service;
	//I need to map the request with home page
	//means when I send the request from clien side like / or /home then spring to call controller
	//where I have done url mapping for certain url certain method is been called behind the secene
	@RequestMapping({"/","/home"})
	public String home() {
		return "home";
		//when ever we send the two request the controller will be executing this method where we are calling this home page
		//we are able to call homepage with these url request.
		//now let's try to handle the another request with url addjob for that purpose we need to create separate controller 
	}
	
	@RequestMapping("/addjob")
	public String addjobs() {
		System.out.println("inside add jobs method..");
		return "addjob";
		//we are able to call addjob jsp page using this controller method for specific request
		//we need to handle one more request after submiting the form details
		//for that purpose we need to make use of another controller method to handle the request.
	}
	
	@PostMapping("/handleForm")
	public String sucessPage(JobPost job) {
		//here we are handling the request which is of type post
		//well here I'm trying to store the form data using the post request 
		//for that purpose we can make use of postmapping annotation in a controller method by which we can know that specific method is saving the data somewhere
		//somewhere means this method has to accept the data send from form then send it to success.jsp page.
		//success.jsp page is expecting jobpost object from us of class JobPost
		//inside the model class object can we add the form data then pass it to jsp page via controller can we do that
		//yes we can do that but we are creating service layer as well as repository layer
		//inside the service layer we will writing the business logic . controller will interacting with this service layer
		//in our project we are not making use of database to store the job details well we can also do that by creating repository layer.
		//simply we are making use of arraylist to store all the job details.
		//and when we do the view jobs then also we are fetching the jobs details from the arraylist.which is basically created inside the repository layer.
		//we need to interact with service layer which will have two methods save data as well as fetch details.
		//let's create the service layer.here. which will contain methods like for saving the form details and fetching the form details
		//this service class will interact with repository layer 
		//inside the repository layer we will be creating a sample arraylist where we are storing all the job details
		//and there will be method from which we can fetch all the data from arraylist.
		//before that let's create a pojo class which will contain all the fields which is present inside form
		//success.jsp page is expecting to it should get the object for JobPost class
		//so we have created the JobPost class which contain certain feilds.
		//so we need to create the object for this class using @Component annotation
		//using this annotation spring will create the bean for this class in the ioc container.
		//so know when we will submit details then controller will execute this method.
		//where we are trying to save the data of JobPost class inside the arraylist which is created inside the repository via service layer.
		//then we will fetch the JobPost object then store it in model object and pass it to success.jsp page where it will print the job details.
		//now let's create the service layer
		//once we have created the service layer as well repo layer 
		System.out.println("inside the sucess page ");
		service.savedata(job);
		
		return "success";
	}
	//know I want to handle one more request I need to handle using controllers

	@GetMapping("/viewJobs")
	public String viewJobs(Model model) {
	    List<JobPost> jobsdetails = service.getdetails();
	    System.out.println(jobsdetails);

	    // Add data to the model
	    model.addAttribute("jobPosts", jobsdetails);

	    // Return only the view name (Spring resolves it to viewalljobs.jsp)
	    return "viewalljobs";
	}
}
