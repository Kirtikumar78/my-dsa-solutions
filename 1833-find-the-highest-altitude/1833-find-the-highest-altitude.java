class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        for(int i=1;i<n;i++){
            gain[i]=gain[i-1]+gain[i];
        }
        int maxAltitude=0;
        for(int i=0;i<n;i++){
            if(gain[i]>maxAltitude){
                maxAltitude=gain[i];
            }
            
        }
        return maxAltitude;
    }
}