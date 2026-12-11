/* Q2. Vehicle System
Create two interfaces Engine and MusicSystem.

Engine: startEngine()

MusicSystem: playMusic()

Create a class Car implementing both interfaces.

*/

interface Engine{
	void startEngine(int number, int second);
		
	

}
interface MusicSystem{
	void playMusic();
		
	
}
class Car implements Engine, MusicSystem {
	public void startEngine(int number, int second){
		System.out.println("Engine starts");
		System.out.println(number+second);
	}
	public void  playMusic(){
		System.out.println("Music starts");
		
		
	}
	public static void main(String[] args){
		Car obj=new Car();
		obj.startEngine(3,43);
		
	}
}