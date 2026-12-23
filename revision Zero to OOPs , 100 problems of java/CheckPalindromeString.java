/*  Check for a palindrome string (ignore case
and spaces)*/

class CheckPalindromeString{
	public static void main(String[] args){
		String name="MAM";
		int start=0;
		int end=name.length()-1;
		boolean palindrome=true;
		for(;start<end;start++,end--){
			
			if(start<end){
				if(name.charAt(start)!=name.charAt(end)){
					palindrome=false;
					break;
				}
			}
			
			if (palindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

		}
	}

}