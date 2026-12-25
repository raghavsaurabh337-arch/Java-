class CheckWhatherTwoString {
    public static void main(String[] args) {

        String firstname = "raghav";
        String secondname = "vahgar";

        boolean anagrams = true;

        // Track which characters are already used
        boolean[] used = new boolean[secondname.length()];

        // Check string length
        if (firstname.length() == secondname.length()) {

            // First string loop
            for (int i = 0; i < firstname.length(); i++) {

                char first = firstname.charAt(i);

                boolean found = false;

                // Second string loop
                for (int j = 0; j < secondname.length(); j++) {

                    char second = secondname.charAt(j);

                    // Compare characters
                    if (first == second && used[j] == false) {

                        found = true;

                        // Mark character as used
                        used[j] = true;

                        break;
                    }
                }

                // If character not found
                if (found == false) {
                    anagrams = false;
                    break;
                }
            }

        } else {
            anagrams = false;
        }

        // Final result
        if (anagrams) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }
    }
}