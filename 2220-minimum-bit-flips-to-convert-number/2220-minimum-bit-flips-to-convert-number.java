class Solution {
    public int minBitFlips(int start, int goal) {
        String str1 = convertToBinary(start);
        String str2 = convertToBinary(goal);
        
        int count = 0;

        while (str1.length() < str2.length()) {
            str1 = "0" + str1;
        }

        while (str2.length() < str1.length()) {
            str2 = "0" + str2;
        }
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                count++;
            }
        }
        return count;
    }

    public String convertToBinary(int x){
        StringBuilder res = new StringBuilder();

        while (x > 0) {
        if (x % 2 == 1) {
            res.append("1");
        } else {
            res.append("0");
        }
        x /= 2;
    }

    return res.reverse().toString();
    }
}