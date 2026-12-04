class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int c=0;
        for(char x:stones.toCharArray())
            if(jewels.indexOf(x)>=0) c++;
        return c;
    }
}