/* Count vowels, consonants, digits and special characters */

class CountVowels{
	public static void main(String[] args){
		String name="raghav@314";
		int vowels=0;
		int consonants=0;
		int digits=0;
		int specialcharacters=0;
		for(int i=0;i<name.length();i++){
			if(name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o' || name.charAt(i)=='u'){
				vowels++;
				System.out.print("\nVowels "+name.charAt(i));
			}else if(name.charAt(i)>='0' && name.charAt(i)<='9'){
				digits++;
				System.out.print(name.charAt(i)+"  ");
			}
			else if(name.charAt(i)>='a'&& name.charAt(i)<='z'){
				consonants++;
					System.out.print(name.charAt(i)+"  ");
			}
			else{
				specialcharacters++;
					System.out.print(name.charAt(i)+"  ");
			}
		}
		System.out.print("Total count vowels   	"+vowels);
		System.out.println("Total count   digits	"+digits);
		System.out.println("Total count  consonants 	"+consonants);
		System.out.println("Total count  special characters 	"+specialcharacters);
	}
}