class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long min=Integer.MAX_VALUE;
        int res=0;
        long n1=0,n2=0;
        for(int j=0;j<n;j++){
                n1+=nums[j];
        }
        long[] arr=new long[n];
        for(int i=0;i<n;i++){
            n2+=nums[i];
            long n3=0;
            n3=n1-n2;
            long r=n2/(i+1);
            if((n-i-1)!=0)
            n3=n3/(n-i-1);
            arr[i]=Math.abs(r-n3);
            if(arr[i]<min){
                res=i;
                min=arr[i];
            }
        }
        return res;
    }
}