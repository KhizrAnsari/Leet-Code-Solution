class Solution {
    public String resultingString(String s) {
        // stack holds the letters that are still kept (as numbers 0..25)
        Deque<Integer> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            int ci = (int) (c - 'a');
            boolean toRemove = false;

            if (!stack.isEmpty()) {
                int peek = stack.peekLast();

                // circular case: 'a' and 'z' are consecutive
                if (ci == 0 && peek == 25) {
                    toRemove = true;
                } else if (ci == 25 && peek == 0) {
                    toRemove = true;
                } else {
                    // normal case: neighbouring letters
                    if (Math.abs(peek - ci) == 1) {
                        toRemove = true;
                    }
                }
            }

            if (toRemove) {
                stack.pollLast();       // the pair cancels out
            } else {
                stack.offerLast(ci);    // keep the character
            }
        }

        // convert the remaining numbers back to letters
        StringBuilder sb = new StringBuilder();
        for (int c : stack) sb.append((char) (c + 'a'));

        return sb.toString();
    }
}