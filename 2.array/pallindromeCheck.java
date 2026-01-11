public class pallindromeCheck {

    // Remove the Special Characters in the text
    public static String removeSpesificCharacters(String text){
        String text1="";

        for(int i=0; i<text.length(); i++){
            if((text.charAt(i)>='A' && text.charAt(i)<='Z') || (text.charAt(i)>='a' && text.charAt(i)<='z')){
                text1 += text.charAt(i);
            }
        }
        System.out.println("Remove special character text : " + text1);
        return text1;
        
    }

    public static void main(String[] args){
        String text = "Madam I'm Adam.";


        String text1 = removeSpesificCharacters(text);

        text1 = text1.toLowerCase();
        System.out.println("orginal text lowercase text : " + text1);
        String reverse = "";

        //reverse the text
        for(int i=0; i<text1.length(); i++){
            reverse = reverse + text1.charAt(i);
        }
        //reverse text convert to lower case
        reverse = reverse.toLowerCase();
        System.out.println("reverse text : " + reverse);

        //check the equial or not text1 and reverse
        if(text1.equals(reverse)){
            System.out.print("\nIs a palindrome\n");
        }else{
            System.out.print("\nIs not palindrome\n");
        }
    }
}
