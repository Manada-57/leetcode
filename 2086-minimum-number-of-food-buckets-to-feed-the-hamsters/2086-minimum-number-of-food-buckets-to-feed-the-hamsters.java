class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int b=0;
        char[] arr=hamsters.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='H'){
                if(i>0 && arr[i-1]=='b'){
                    continue;
                }
                if(i+1<n && arr[i+1]=='.'){
                    arr[i+1]='b';
                    b++;
                }
                else if(i>0 && arr[i-1]=='.'){
                    arr[i-1]='b';
                    b++;
                }
                else
                return -1;
            }
        }
        return b;
    }
}