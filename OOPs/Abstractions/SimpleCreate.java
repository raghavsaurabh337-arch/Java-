abstract class Car{
	abstract void start();
		
	
	void stop(){
		System.out.println("Car stop...");
		
	}
}
class SimpleCreate extends Car{
	public void start(){
		System.out.println("Car starting...");
		
	}
	
	public static void main(String[] args){
		SimpleCreate obj=new SimpleCreate();
		obj.start();
		obj.stop();
		
	}
}