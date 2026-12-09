def maxSubarraySum(arr):

    maxsum = arr[0]
    currsum = arr[0]
    
    for num in arr[1:]:
        currsum = max(currsum+num, num)
        maxsum = max(maxsum, currsum)
        
    return maxsum


arr = [2, 3, -8, 7, -1, 2, 3]
print(maxSubarraySum(arr))