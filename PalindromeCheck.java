class PalindromeCheck {
    public static void main(String[] args) {

        String input = "Was it a car or a cat I saw";

        // 1. Remove spaces and convert to lowercase
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();

        // 2. Reverse the cleaned string
        String reversed = new StringBuilder(cleaned).reverse().toString();

        // 3. Compare
        if (cleaned.equals(reversed)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
