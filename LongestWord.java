class LongestWord {
    public static void main(String[] args) {

        String input = "Java is extremely powerful";

        String[] words = input.split("\\s+");

        String longestWord = "";
        int maxLength = 0;

        for (String word : words) {
            if (word.length() > maxLength) {
                maxLength = word.length();
                longestWord = word;
            }
        }

        System.out.println(longestWord);
        System.out.println("Length: " + maxLength);
    }
}
