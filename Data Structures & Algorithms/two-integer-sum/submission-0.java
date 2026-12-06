class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen=new HashMap<>();
        int i=-1;
        for(int num:nums){
            int temp=target-num;
            i++;
            if(seen.containsKey(temp)){
                return new int[]{seen.get(temp),i};
            }
            seen.put(num, i);
        }
        return new int[0];
    }
}
