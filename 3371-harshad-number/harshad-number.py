class Solution:
    def sumOfTheDigitsOfHarshadNumber(self, x: int) -> int:
        num = x
        sum = 0
        digit =0
        n=-1
        while num >0:
            digit=num%10
            sum=sum+digit
            num=num//10

        if x%sum == 0:
            return sum
        
        return n