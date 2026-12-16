public class StringUtils {
    public static String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    public static int countVowels(String str) {
        int sumVowels = 0;
        str = str.toLowerCase();
        String vowels = "aeiou";
        for (int i = 0; i < str.length(); i++) {
            if (vowels.indexOf(str.charAt(i)) != -1) {
                sumVowels++;
            }
        }
        return sumVowels;
    }

    public static boolean isPalindrome(String str) {
        str = str.replaceAll("\\s+", "").toLowerCase();
        if (str.equals(reverse(str))) {
            return true;
        }
        return false;
    }

    public static int countWords(String str) {
        if (str.isBlank()) {
            return 0;
        }
        String[] words = str.strip().split("\\s+");
        return words.length;
    }

    public static String removeSpaces(String str) {
        return str.replaceAll("\\s+", "");
    }

    public static int countChar(String str, char ch) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if(ch ==  str.charAt(i)) {
                count++;
            }
        }
        return count;
    }
}
