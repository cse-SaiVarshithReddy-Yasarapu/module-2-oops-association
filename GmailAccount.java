public class GmailAccount{
	private String firstname;
	private String lastname;
	private long contactnumber;
	private String mailid;
	private String password;
	GmailAccount(){
		    
	}
	public void set(String firstname,String lastname,String password,long contactnumber) {
		this.password = password;
		this.firstname= firstname;
		this.lastname= lastname;
		this.contactnumber= contactnumber;
	}
	


	public String getfirstname() {
		return firstname;
	}
	public String getlastname() {
		return lastname;
	}
	public long getcontactnumber() {
		return contactnumber;
	}


}