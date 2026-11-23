# Question   
Design an algorithm that accepts a stream of integers and retrieves the product of the last k integers of the stream.

Implement the ProductOfNumbers class:

ProductOfNumbers() Initializes the object with an empty stream.
void add(int num) Appends the integer num to the stream.
int getProduct(int k) Returns the product of the last k numbers in the current list. You can assume that always the current list has at least k numbers.
The test cases are generated so that, at any time, the product of any contiguous sequence of numbers will fit into a single 32-bit integer without overflowing.


# Code (in Python)  
```
class ProductOfNumbers:

    def __init__(self):
        self.l = [1]
        self.last_zero = -1
        self.curr = 0
    def add(self, num: int) -> None:
        if(num==0): 
            self.last_zero = self.curr
            self.l.append(self.l[-1])
        else: self.l.append(self.l[-1]*num)
        self.curr+=1
    def getProduct(self, k: int) -> int:
        if(self.curr - self.last_zero <= k): return 0
        return self.l[-1]//self.l[-k-1]

````
