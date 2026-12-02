# Question  
You are given a string `s`, and an array of pairs of indices in the string pairs where `pairs[i]` = `[a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.      
# Approach  
1. We use **Disjoint Set Union** for this problem.
2. At every index we greedily pick the next smallest available lexicographical character in its component. 
# Code (in C++)    
```
class Solution {
public: 
    int get_parent(int i, vector<int>& parent){
        if(parent[i]==i) return i;
        return parent[i] = get_parent(parent[i] , parent);
    }
    void union_by_size(int x , int y, vector<int>& parent , vector<int>& sizes){
        get_parent(x , parent);
        get_parent(y , parent);
        if(parent[x] == parent[y]) return;
        if(sizes[parent[x]] > sizes[parent[y]]){
            sizes[parent[x]]+=sizes[parent[y]];
            parent[parent[y]] = parent[x];
        }
        else{
            sizes[parent[y]] += sizes[parent[x]];
            parent[parent[x]] = parent[y];
        }
        return;
    }
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        unordered_map<int , vector<char>>mp;
        int n = s.length();
        vector<int>sizes(n , 1);
        vector<int>parent(n);
        for(int i = 0 ;i<n ; ++i) parent[i] = i;
        for(auto& pair : pairs){
            union_by_size(pair[0] , pair[1] , parent , sizes);
        }
        for(int i = 0; i<n ;++i) get_parent(i , parent);
        for(int i = 0 ; i<n ; ++i) mp[parent[i]].push_back(s[i]);
        for(auto& it : mp) sort((it.second).begin() , (it.second).end());
        unordered_map<int , int>ptr;
        for(int i = 0 ; i<n ; ++i) ptr[parent[i]] = 0;
        string ans = "";
        for(int i = 0;  i<n ; ++i){
            ans+=mp[parent[i]][ptr[parent[i]]];
            ptr[parent[i]]++;
        }
        return ans;
    }
};
```
