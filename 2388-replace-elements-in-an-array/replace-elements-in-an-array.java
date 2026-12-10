class Solution {

    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer, Integer> mpp = new HashMap<>();

        int n = nums.length;
        for (int i=0; i<n; i++) {

            mpp.put(nums[i], i);
        }

        for (int i[] : operations) {

            nums[mpp.get(i[0])] = i[1];

            mpp.put(i[1], mpp.get(i[0]));
            mpp.remove(i[0]);
        }

        return nums;
    }
}