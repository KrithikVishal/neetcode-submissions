class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        Set<List<Integer>> result=new HashSet<>();
        int temp;
        for(int i=0; i<nums.length; i++){
            Set<Integer> check=new HashSet<>();
            for(int j=i+1; j<nums.length; j++){
                temp=-(nums[i]+nums[j]);
                if(!check.contains(temp)){
                    check.add(nums[j]);
                }
                else{
                    List<Integer> triplet=Arrays.asList(nums[j],nums[i],temp);
                    Collections.sort(triplet);
                    result.add(triplet);
                }
            }
        }
        return new ArrayList<>(result);
    }
}
