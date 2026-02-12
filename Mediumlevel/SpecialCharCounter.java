public class SpecialCharCounter {
    public static void main(String[] args) {
        String statement = "Modi Birthday @ September 17, #&$% is the wishes code for him.";
        int specialCharCount = 0;

        for (int i = 0; i < statement.length(); i++) {
            char ch = statement.charAt(i);

            // Check if it is NOT a letter, NOT a digit, and NOT a space
            if (!Character.isLetter(ch) && !Character.isDigit(ch) && !Character.isWhitespace(ch)) {
                specialCharCount++;
            }
        }

        System.out.println("Number of special Characters: " + specialCharCount);
    }
}