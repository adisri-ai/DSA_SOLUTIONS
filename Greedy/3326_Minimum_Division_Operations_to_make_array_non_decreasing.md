# Question 
You are given an integer array nums.

Any positive divisor of a natural number x that is strictly less than x is called a proper divisor of x. For example, 2 is a proper divisor of 4, 

while 6 is not a proper divisor of 6. You are allowed to perform an operation any number of times on nums, where in each operation you select any one

element from nums and divide it by its greatest proper divisor. Return the minimum number of operations required to make the array non-decreasing.

If it is not possible to make the array non-decreasing using any number of operations, return -1.    

# Code (in C++)  
``` 
class Solution {
public:
    static vector<int> v;

    static void init() {
        if (!v.empty()) return;

        v.assign(1e6 + 1, -1);

        for (int i = 2; i * i <= 1e6; i++) {
            if (v[i] != -1) continue;

            for (int j = i * i; j <= 1e6; j += i) {
                if (v[j] == -1)
                    v[j] = i;
            }
        }
    }

    int minOperations(vector<int>& nums) {
        init();

        int n = nums.size();
        int ans = 0;

        for (int i = n - 2; i >= 0; --i) {
            if (nums[i] <= nums[i + 1]) continue;

            if (v[nums[i]] == -1 || v[nums[i]] > nums[i + 1])
                return -1;

            ans++;
            nums[i] = v[nums[i]];
        }

        return ans;
    }
};

vector<int> Solution::v;  
```
