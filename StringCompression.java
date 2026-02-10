class StringCompression {
    public static void main(String[] args) {

        String input = "aaabbcccc";
        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 0; i < input.length(); i++) {

            // Count consecutive characters
            if (i < input.length() - 1 && input.charAt(i) == input.charAt(i + 1)) {
                count++;
            } else {
                // Append character
                result.append(input.charAt(i));

                // Append count only if > 1
                if (count > 1) {
                    result.append(count);
                }

                count = 1; // reset for next character
            }
        }
    }
}
        
