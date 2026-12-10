class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int n=numBottles;
        int m=numBottles;
        while(m>=numExchange){
            int o=m/numExchange;
            n+=o;
            m=(m%numExchange)+o;
        }
        return n;
    }
}
