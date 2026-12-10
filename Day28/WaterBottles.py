class Solution:
    def numWaterBottles(self, numBottles: int, numExchange: int) -> int:
        n=numBottles
        m=numBottles
        while m>=numExchange:
            o= m//numExchange
            n+=o
            m=(m%numExchange)+o
        return n
