class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> hash = new HashMap<>();
        
        for ( int i =0; i<nums.length; i++){
            int val = nums[i];
            if (hash.containsKey(val) && i - hash.get(val) <=k ) {
                return true;
            }
            hash.put(val, i);
        }

        return false;
    }
}