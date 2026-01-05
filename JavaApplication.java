class JavaApplication{
	public static void execution() {

		Student student=new Student(1,"Reddy","reddy@gmail.com",987654321l);
		student.displayStudentInfo();
		Project project=new Project(1,"RedHuk Project","Java Based Application");
		student.setProject(project);
		student.readProject();
		student.updateProject(1,"Howley","Howley Based Application");
		student.readProject();
		student.deleteProject(1);
		student.readProject();

	}
}