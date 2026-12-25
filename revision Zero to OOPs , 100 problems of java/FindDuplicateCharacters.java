/*  Find duplicate characters and their frequency */
class FindDuplicateCharacters{
	public static void main(String[] args){
		String name = "programming";
		
		for(int i=0;i<name.length();i++){
			int frequency=0;
			for(int j=i;j<name.length();j++){
				if(name.charAt(i)==name.charAt(j)){
					frequency++;
					
				}			
			
			}			
			System.out.println("Matching " + name.charAt(i)
                        + " = " + frequency);
		}
	
	}
}