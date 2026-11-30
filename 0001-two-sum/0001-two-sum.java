class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer,Integer> map=new HashMap<>();
       int n=nums.length;
       for(int i=0;i<n;i++){
        int needed=target-nums[i];
        if(map.containsKey(needed)){
            return new int[]{map.get(needed),i};
        }
        map.put(nums[i],i);
       }
       return new int[]{};
    }
}