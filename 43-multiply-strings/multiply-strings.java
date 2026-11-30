class Solution {
    public String multiply(String num1, String num2) {
        int n = num1.length();
        int m = num2.length();
        int[] res = new int[m + n];
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        for (int i = n - 1; i >= 0; i--) {
            for (int j = m - 1; j >= 0; j--) {
                int d1 = num1.charAt(i) - '0'; // 3
                int d2 = num2.charAt(j) - '0'; // 6
                int mul = d1 * d2 + res[i + j + 1];
                res[i + j + 1] = mul % 10;
                res[i + j] += mul / 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<res.length;i++){
            if(sb.length() == 0 && res[i] == 0){
                continue;
            }
            sb.append(res[i]);
        }
        return sb.toString();
    }
}