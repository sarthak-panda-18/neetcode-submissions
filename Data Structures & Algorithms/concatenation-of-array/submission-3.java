class Solution {
    public int[] getConcatenation(int[] a) {
       int n = a.length;
       int ans [] =  new int[2*n];
       for(int i=0;i<n;i++){
        ans[i]=a[i];
        ans[i+n]=a[i];
       }
       return ans;
    }
}