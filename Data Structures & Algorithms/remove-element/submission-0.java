class Solution {
    public int removeElement(int[] a, int val) {
        int n = a.length;
        int i=0;
        while(i<n){
            if(a[i]==val){
                for(int j=i;j<n-1;j++){
                    a[j]=a[j+1];
                }
                n--;
            }
            else{
                i++;
            }
        }
        return n;
    }
}