class Solution {
    public boolean halvesAreAlike(String s) {
        int c=0,n=s.length()/2;
        String v="aeiouAEIOU";
        for(int i=0;i<n;i++){
            if(v.indexOf(s.charAt(i))>=0)c++;
            if(v.indexOf(s.charAt(i+n))>=0)c--;
        }
        return c==0;
    }
}