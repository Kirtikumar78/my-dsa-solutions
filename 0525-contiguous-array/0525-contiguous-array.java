class Solution {
    public int findMaxLength(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                nums[i]=-1;
            }
        }


        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        int sum=0;
        int maxLen=0;
        for(int i=0;i<n;i++){
            sum=sum+nums[i];
            if(map.containsKey(sum)){
                int length=i-map.get(sum);
                maxLen=Math.max(maxLen,length);
            }
            else{
                map.put(sum,i);
            }
        }
        
        return maxLen;
    }
}