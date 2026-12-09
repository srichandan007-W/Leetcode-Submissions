class Solution {
    public String largestOddNumber(String num) {
        int len = num.length();
        int[] arr = new int[len];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = num.charAt(i) - '0';
        }

        int lastoddindex = -1;
        boolean h = false;
        for (int f = 0; f < arr.length; f++) {
            if (arr[f] % 2 != 0) {
                lastoddindex = f;
                h = true;
            }
        }

        if (h == false) {
            return "";
        }
        return num.substring(0, lastoddindex + 1);
    }
}