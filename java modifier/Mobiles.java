/* 8. Create a Mobile class with a public method and a private method. Call both methods inside the same class.
*/
class Mobile{
	public void mobileDetails(){
		String name="iphone";
		String ram="5GB , 128";
		String processing="2.4";
		String rearCamera="48px";
		String frontCamera="8px";
		System.out.println("Mobile Detail : "+name+"  "+" RAM "+ram+"  processing "+ processing+" RearCamera "+ rearCamera+"  frontCamera "+ frontCamera);
		
		
	}
	private void batteryDetails(){
		String batteryPower="4500 mh";
		String batterybackup="12hr";
		String fullchargin="1.5 hr";
		System.out.println("batteryPower "+batteryPower+"  batterybackup "+batterybackup+"  fullchargin "+ fullchargin);
		
		
	}
	void display(){
		batteryDetails();
	}
}


class Mobiles{
	public static void main(String[] args){
		Mobile obj=new Mobile();
		obj.mobileDetails();
		obj.display();
		
	}
}