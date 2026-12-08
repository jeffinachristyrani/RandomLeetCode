class Solution {
    public int[] searchRange(int[] n, int t) {
        return new int[]{f(n,t,true),f(n,t,false)};
    }
    int f(int[] n, int t, boolean b) {
        int l=0,r=n.length-1,a=-1;
        while(l<=r) {
            int m=(l+r)/2;
            if(n[m]==t) {
                a=m;
                if(b) r=m-1;
                else l=m+1;
            } else if(n[m]<t) l=m+1;
            else r=m-1;
        }
        return a;
    }
}
