/*  Capitalize the first letter of each word	*/

class CapitalizeFirstLetter{
	public static void main(String[] args){
		
        String str = "hello world java programming";

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            if (i == 0 || str.charAt(i - 1) == ' ') {
                result = result + Character.toUpperCase(str.charAt(i));
            } else {
                result = result + str.charAt(i);
            }
        }

        System.out.println(result);
	}
}