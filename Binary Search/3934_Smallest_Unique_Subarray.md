# Question  
You are given an integer array nums.

Find the minimum length of a subarray that is not identical to any other subarray in nums.

Return an integer denoting the minimum possible length of such a subarray.

Two subarrays are considered identical if they have the same length and the same elements in corresponding positions.  

# Code (in C++)  
```
class Solution {
    using ll = long long;

    const ll MOD1 = 1000000007;
    const ll MOD2 = 1000000009;
    const ll BASE = 911382323;

    bool check(vector<int>& nums, int k) {
        int n = nums.size();

        ll power1 = 1, power2 = 1;

        for (int i = 1; i < k; i++) {
            power1 = power1 * BASE % MOD1;
            power2 = power2 * BASE % MOD2;
        }

        ll h1 = 0, h2 = 0;
        for (int i = 0; i < k; i++) {
            h1 = (h1 * BASE + nums[i]) % MOD1;
            h2 = (h2 * BASE + nums[i]) % MOD2;
        }

        unordered_map<unsigned long long, int> freq;
        int cnt = 0;

        auto insert = [&](ll a, ll b) {
            unsigned long long key =
                (static_cast<unsigned long long>(a) << 32) |
                static_cast<unsigned long long>(b);

            if (freq[key] == 0)
                cnt++;
            else if (freq[key] == 1)
                cnt--;

            freq[key]++;
        };

        insert(h1, h2);

        for (int i = k; i < n; i++) {
            ll outgoing = nums[i - k];
            ll incoming = nums[i];

            h1 = (h1 - outgoing * power1 % MOD1 + MOD1) % MOD1;
            h1 = (h1 * BASE + incoming) % MOD1;

            h2 = (h2 - outgoing * power2 % MOD2 + MOD2) % MOD2;
            h2 = (h2 * BASE + incoming) % MOD2;

            insert(h1, h2);
        }

        return cnt > 0;
    }

public:
    int smallestUniqueSubarray(vector<int>& nums) {
        int n = nums.size();

        int low = 1, high = n;
        int ans = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (check(nums, mid)) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
};

```
