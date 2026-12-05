class Solution {
    public String resultingString(String s) {
        // StringBuilder sb = new StringBuilder(s);

        // int i = 0;

        // while (i < sb.length() - 1) {
        //     char a = sb.charAt(i);
        //     char b = sb.charAt(i + 1);

        //     if (Math.abs(a - b) == 1 || Math.abs(a - b) == 25) {
        //         sb.delete(i, i + 2);
        //         i = 0;
        //     } else {
        //         i++;
        //     }
        // }

        // return sb.toString();

        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);

                // Check if characters are consecutive
                if (Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            // Push current character
            stack.append(ch);
        }

        return stack.toString();

    }
}