class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
         int ans=0,temp=0,l=0;
        for(int i=0;i<arr.length;i++)
        {
          temp+=arr[i];
          if(i-l==k)
          {
              temp-=arr[l];
              
              l++;
             
          }
          if(i-l+1==k){
           if(temp/k>=threshold)
              {
                  ans++;
              }
          }
        }
        return ans;
    }
}