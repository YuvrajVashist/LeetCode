class Solution {
    public int compress(char[] chars) {
        int index = 0;
        for (int i = 0; i < chars.length; i++) {
            char curr = chars[i];
            int count = 0;

            while (i < chars.length && curr == chars[i]) {
                count++;
                i++;
            }
            if (count > 1) {
                //here we are doint two steps
                // 1 store current charater to chars
                // 2 now store its integer value to chars 
                chars[index++] = curr;
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[index++] = c;
                }
            } else
                chars[index++] = curr;
            i--;
        }
        return index;
    }
}