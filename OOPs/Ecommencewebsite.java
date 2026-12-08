
import java.util.*;
class Usercreate {
	private String username;
	private String password;
	String email;
	Usercreate(String username,String email, String password){
		this.username=username;
		this.email=email;
		this.password=password;
		
		
		
	}
	String getusername(){
		return username;
	}
	String getpassword(){
		return password;
	}
	
	
}
class Website extends Usercreate {
	Website(String username,String email,String password){
		super(username,email,password);
		
	}
	
	void login(String username,String password){
		
		if(getusername().equals(username) && getpassword().equals(password)){
			System.out.println("Successful login");
		}
		else{
			System.out.println("enter username and password correct");

		}
	}
	
	
}

class Ecommencewebsite{
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		
			System.out.println("create a username,password and mobile number and Enter ");
		String username=sc.next();
		String email=sc.next();
		String password=sc.next();
		Website obj=new Website(username,email,password);
		
		
		
		
		
		System.out.println("Enter the user name and password");
		String usernamelogin=sc.next();
		String passwordlogin=sc.next();
		
		obj.login(usernamelogin,passwordlogin);
		
		
	}
}