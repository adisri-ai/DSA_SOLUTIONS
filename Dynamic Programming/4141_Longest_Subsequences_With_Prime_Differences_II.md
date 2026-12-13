# Question  
``` 
You are given an integer array nums.

A subsequence of nums is called good if the absolute difference between every pair of adjacent elements in the subsequence is a prime number.

In other words, if a subsequence is [nums[i1], nums[i2], ..., nums[ik]], where i1 < i2 < ... < ik, then abs(nums[ij] - nums[ij-1]) must be prime for every  

2 <= j <= k.  A subsequence consisting of a single element is always considered good.

Return the length of the longest good subsequence of nums.

Notes:

A subsequence is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.
A prime number is a natural number greater than 1 with only two factors, 1 and itself.
Here, abs(x - y) represents the absolute difference between x and y.  
``` 

# Code (in C++)  
``` 
class Solution {
public:
    int longestGoodSubsequence(vector<int>& nums) {
        int n = nums.size();
        static vector<int> prime = [](){
            vector<int>v(1e7+2 , 1);
            v[0] = 0;
            v[1] = 0;
            for(long long i = 2LL ; i<=1e7+1 ; ++i){
                if(!v[i]) continue;
                for(long long j = i*i ; j<=1e7+1 ; j+=i) v[j] = 0;
            }
            return v;
        }();
        vector<int>dp(n , 1);
        for(int i = 0 ; i<n ; ++i){
            for(int j = i+1 ; j<n ; ++j){
                if(prime[abs(nums[j]-nums[i])]) dp[j] = max(dp[j] , 1 + dp[i]);
            }
        }
        return *max_element(dp.begin() , dp.end());
    }
};  
```
