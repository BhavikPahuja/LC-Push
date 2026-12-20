
class Solution {
    
    public long subArrayRanges(int[] nums) {
    
        int n =nums.length;
    
        int maxStack[] =new int[n];
        int minStack[] =new int[n];

        int maxTop = -1, minTop = -1;
        long maxSum = 0, minSum = 0;
        
        for(int i = 0; i <= n; i++) {
        
            while(maxTop >= 0 && (i == n || nums[maxStack[maxTop]] < nums[i])) {

                int mid= maxStack[maxTop--];
                int left= maxTop >= 0 ? maxStack[maxTop] : -1;

                long count =(long)(mid - left) * (i - mid);
                maxSum +=count * nums[mid];
            }
            while(minTop >= 0 && (i== n || nums[minStack[minTop]] > nums[i])) {

                int mid =minStack[minTop--];
                int left =minTop >= 0 ? minStack[minTop] : -1;

                long count =(long)(mid - left) * (i - mid);
                minSum += count *nums[mid];
            }
            if(i <n) {
                
                maxStack[++maxTop] =i;
                minStack[++minTop]= i;
            }
        }
        return maxSum -minSum;
    }
}