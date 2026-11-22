# Question  
``` 
You are given an integer array nums.

In one operation, choose any subarray of the current array with length at least two and delete it. The cost of this operation is the sum of the first and  

last elements of the chosen subarray.

After each operation, the remaining elements are concatenated in their original order.

Return the minimum total cost required to delete the entire array.

A subarray is a contiguous non-empty sequence of elements within an array.  
```  

# Code (in C++)  
``` 
class Solution {
public:
    long long minCost(vector<int>& nums) {
        int n = nums.size();
        long long ans = (long long)(nums[0]) + (long long)(nums[n-1]);
        vector<long long>v;
        for(int i = 1 ; i<n-1 ; ++i) v.push_back((long long)(nums[i]));
        sort(v.begin() , v.end());
        long long sum = 0LL;
        long long f = ans;
        for(int i = 0 ; i<v.size() ; ++i){
            sum+=v[i];
            if(i%2) f = min(f , ans + sum);
        }
        return f;
    }
};  
```
