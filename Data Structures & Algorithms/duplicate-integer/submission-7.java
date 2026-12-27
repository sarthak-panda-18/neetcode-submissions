class Solution {
    public boolean hasDuplicate(int[] a) {
        Arrays.sort(a);
        int n = a.length;
        for(int i=0;i<n-1;i++){
            if(a[i]==a[i+1])
                return true;
        }
        return false;
    }
}