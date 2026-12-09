/* 3. Create a Counter class with a static variable count. Create 3 objects and increase count each time. Display the total count.
*/
class Counter{
	static int count=0;
	Counter(){
		count++;
	}
}
class CounterObject{
	
	public static void main(String[] args){
		Counter obj1=new Counter();
		Counter obj2=new Counter();
		Counter obj3=new Counter();
		System.out.println(Counter.count);
		
	}
}