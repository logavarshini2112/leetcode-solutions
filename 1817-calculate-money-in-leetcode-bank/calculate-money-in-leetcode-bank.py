class Solution:
    def totalMoney(self, n: int) -> int:
        total=0
        nextweek=1
        for i in range(n):
            total=total+nextweek+(i%7)
            if i%7 == 6:
                nextweek = nextweek+1
        
        return total
       
        