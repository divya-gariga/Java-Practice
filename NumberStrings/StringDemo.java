package NumberStrings;

public class StringDemo {
    public static void main(String[] args) {
        String palindrome = "dot saw I was tod";
        int len=palindrome.length();
        char[] destination=new char[len];
        for(int i=0;i<=(len/2);i++){

            if((palindrome.charAt(i))!=palindrome.charAt(len-i-1)){
                System.out.println((palindrome.charAt(i))+" "+palindrome.charAt(len-i-1));
                System.out.println("False");
                break;
            }
            if(i==len/2)
                System.out.println("True");
        }
        palindrome.getChars(1,len,destination,0);
        System.out.println(palindrome.toString());
  //        int len = palindrome.length();
//        char[] tempCharArray = new char[len];
//        char[] charArray = new char[len];
//
//        // put original string in an
//        // array of chars
//        for (int i = 0; i < len; i++) {
//            tempCharArray[i] =
//                    palindrome.charAt(i);
//        }
//
//        // reverse array of chars
//        for (int j = 0; j < len; j++) {
//            charArray[j] =
//                    tempCharArray[len - 1 - j];
//        }
//
//        String reversePalindrome =
//                new String(charArray);
//        System.out.println(reversePalindrome);


    }
}
