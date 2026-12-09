import sys

## Method 1:- Naive approach (Brute force)
def maxRectSum_method1(mat):
    # code here
    n = len(mat) # Row count
    m = len(mat[0]) # Column count
    
    maxSum = -sys.maxsize-1 # Minimum possible number
    
    for up in range(n):
        for left in range(m):
            for down in range(up, n):
                for right in range(left, m):

                    # Calculate the sum of the sub matrix
                    # in range (up, left, down, right)
                    submatrixsum = 0
                    
                    for i in range(up, down+1):
                        for j in range(left, right+1):
                            submatrixsum += mat[i][j]

                    # Update maxsum if a larger sum is found        
                    maxSum = max(maxSum, submatrixsum)
                    
    return maxSum


# Method 2:- Kadanes Algorithm
class kadanes:
    # It is the kadanes algorithm of 1D.
    def maxSubarraySum(self, arr):

        maxsum = arr[0]
        currsum = arr[0]
        
        for num in arr[1:]:
            currsum = max(currsum+num, num)
            maxsum = max(maxsum, currsum)
            
        return maxsum

    def maxRectSum_method2(self, mat):
        rows = len(mat) # Row count
        cols = len(mat[0]) # Column count

        maxSum = -sys.maxsize - 1  # Minimum possible number

        for left in range(cols): # Move left boundary from left to right on each column one by one
            temp = [0] * rows

            for right in range(left, cols): # Move right boundary from left to right for each left boundary

                for row in range(rows): # Update the temp row with the sum of all element of that submatrix 
                    temp[row] += mat[row][right]

                sumValue = self.maxSubarraySum(temp) # set the up and down boundary for sub matrix

                maxSum = max(maxSum, sumValue) # set all the four boundary for sub matrix

        return maxSum

## The main code is start from here
if __name__ == "__main__":

    mat = [
        [1, 2, -1, -4, -20],
        [-8, -3, 4, 2, 1],
        [3, 8, 10, 1, 3],
        [-4, -1, 1, 7, -6],
        [3, 8, 9, 1, 3],
        [-2, -3, 8, 1, -1]
    ]

    print(f"Method 1:- {maxRectSum_method1(mat)}") ## It give us TLE.
    obj = kadanes() # You have to create an object of the class before calling any function.
    print(f"Method 2:- {obj.maxRectSum_method2(mat)}")