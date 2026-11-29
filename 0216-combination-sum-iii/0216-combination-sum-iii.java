class Solution {
    static void solve(int candidates[],int target,List<List<Integer>> ans,List<Integer>output,int index,int count,int k){
        if(count>k)return;
        if(count==k && target==0){
            ans.add(new ArrayList<>(output));
            return;
        }
        if(index>=candidates.length){
            return;
        }
        
        if(candidates[index]<=target){
        output.add(candidates[index]);
        solve(candidates,target-candidates[index],ans,output,index+1,count+1,k);
        output.remove(output.size()-1);
        }
        while(index+1 <candidates.length && candidates[index]==candidates[index+1]){
            index++;
        }
        solve(candidates,target,ans,output,index+1,count,k);

    }
    public List<List<Integer>> combinationSum3(int k, int n) {
         
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int candidates[]={1,2,3,4,5,6,7,8,9};
        int target=n;
        int count =0;
        solve(candidates,target,ans,output,0,count,k);
        return ans; 
    }
}