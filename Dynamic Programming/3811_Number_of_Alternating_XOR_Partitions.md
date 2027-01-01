# Question  
You are given an integer array nums and two distinct integers target1 and target2.

A partition of nums splits it into one or more contiguous, non-empty blocks that cover the entire array without overlap.

A partition is valid if the bitwise XOR of elements in its blocks alternates between target1 and target2, starting with target1.

Formally, for blocks b1, b2, …:

XOR(b1) = target1
XOR(b2) = target2 (if it exists)
XOR(b3) = target1, and so on.
Return the number of valid partitions of nums, modulo 109 + 7.

Note: A single block is valid if its XOR equals target1.  

# Code (in C++)  
``` 
class Solution {
public:
    int alternatingXOR(vector<int>& nums, int target1, int target2) {
        const long long MOD = 1e9 + 7;
        int n = nums.size();
        
        unordered_map<int, long long> mp1;
        unordered_map<int, long long> mp2;
        
        int curr = 0;
        long long dp1 = 0, dp2 = 0;
        
        mp1[0] = 1;
        mp2[0] = 1;
        
        for (int i = n - 1; i >= 0; --i) {
            curr ^= nums[i];
            
            auto it2 = mp2.find(curr ^ target1);
            dp1 = (it2 != mp2.end()) ? it2->second : 0;
            
            auto it1 = mp1.find(curr ^ target2);
            dp2 = (it1 != mp1.end()) ? it1->second : 0;
            
            mp1[curr] = (mp1[curr] + dp1) % MOD;
            mp2[curr] = (mp2[curr] + dp2) % MOD;
        }
        
        return (int)(dp1 % MOD);
    }
};  
```
