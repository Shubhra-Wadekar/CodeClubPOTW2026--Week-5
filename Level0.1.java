class Solution {
    public List<Integer> findMissingElements(int[] nums) {
       Arrays.sort(nums);
       int curr=nums[0];
       int i=0;
       ArrayList<Integer> ans=new ArrayList<>();
       while(i<nums.length){
        if(curr==nums[i]){
            i++;
            curr++;
        }
        else{
            while(curr!=nums[i]){
                ans.add(curr);
                curr++;
            }
        }
       }


       return ans;
    }
}
