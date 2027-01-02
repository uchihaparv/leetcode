class Solution {
    public int secondHighest(String s) {
        char[] c = s.toCharArray();

        Set<Integer> set = new HashSet<>();

        for(char ch : c) {
            if(Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }

        if(set.size() < 2) return -1;

        int[] arr = new int[set.size()];
        int i = 0;

        for(int num : set) {
            arr[i++] = num;
        }

        Arrays.sort(arr);

        return arr[arr.length - 2];
    }
}