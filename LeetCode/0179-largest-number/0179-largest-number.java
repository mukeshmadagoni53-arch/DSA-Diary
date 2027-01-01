class Solution {
    public String largestNumber(int[] nums) {
        String arr[] = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = String.valueOf(nums[i]);
        }
        Arrays.sort(arr, (a, b) -> {
            String ab = a + b;
            String ba = b + a;
            return ba.compareTo(ab);
        });
        if (arr[0].equals("0")) { //for all zeros in arr
            return "0";
        }
        StringBuilder st = new StringBuilder();
        for (String s : arr) {
            st.append(s);
        }
        return st.toString();

    }
}