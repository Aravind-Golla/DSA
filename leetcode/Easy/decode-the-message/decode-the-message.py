class Solution:
    def decodeMessage(self, key: str, message: str) -> str:
        temp=97
        dic={}
        ans=""
        for i in key:
            if i!=" " and i not in dic:
                dic[i]=chr(temp)
                temp+=1
        for i in message:
            if i == " ":
                ans+=i
            else:
                ans+=dic[i]
        return ans
  
        