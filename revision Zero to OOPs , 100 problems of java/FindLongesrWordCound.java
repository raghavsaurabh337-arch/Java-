/*  Find the longest word; count the words	*/
class FindLongesrWordCound{
public static void main(String[] args){
	String name="I am saurabh singh raghav";
	String[] word=name.split(" ");
	int count=0;
	String longest="";
	for(int i=0;i<word.length;i++){
		if(word[i].length()>longest.length()){
			longest=word[i];
		}
		count++;
		
	}
	System.out.println("Total word in String "+count);
	System.out.println("longest word:"+longest);
	
}
}