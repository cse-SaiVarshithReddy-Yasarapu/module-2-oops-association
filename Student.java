public class Student {
	private int id;
	private String name;
	private String mailId;
	private long contactNumber;
	private Project project;

	public Student(){

	}
	public Student(int id,String name,String mailId, long contactNumber){
		this.id=id;
		this.name=name;
		this.mailId=mailId;
		this.contactNumber=contactNumber;
	}


	public int getId(){
		return id;
	}
	public void setId(int id){
		this.id=id;
	}

	public String getName(){
		return name;
	}
	public void setName(String name){
		this.name=name;
	}
	public String getMail(){
		return mailId;
	}
	public void setMail(String name){
		this.mailId=mailId;
	}
	public long getContactNumber(){
		return contactNumber;
	}
	public void setContactNumber(String name){
		this.contactNumber=contactNumber;
	}

	public void displayStudentInfo(){
		System.out.println("Student Info");
		System.out.println("-------------");
		System.out.println("id :"+id);
		System.out.println("name :"+name);
		System.out.println("MailId :"+mailId);
		System.out.println("ContactNumber :"+contactNumber);
	}
	public void setProject(Project project){
		this.project=project;
	}
	public Project getProject(){
		return project;
	}

	public void createProject(Project project){
		if(this.project==null && project != null){
			this.project=project;
			System.out.println("Project Created Successfully");

		}
		else{
			System.out.println("Project Not Created");
		}
	}

	public void readProject(){
		if(this.getProject() != null){
			this.getProject().displayProjectInfo();
			System.out.println("Project Displayed Successfully");
		}
		else{
			System.out.println("Project Not Displayed");
		}
	}

	public void updateProject(int id, String name, String description){
		if(id>0 && name!= null && description != null){
			if(getProject().getId() == id){
				getProject().setName(name);
				getProject().setDescription(description);
				System.out.println("Project Updated");
			}
			else{
				System.out.println("Project Not Updated");
			}
		}
		else{
			System.out.println("Invalid Data");
		}

	}

	public void deleteProject(int id){
		if(id >0){
			setProject(null);
		}
	}

	



}