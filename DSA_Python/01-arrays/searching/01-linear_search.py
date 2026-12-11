def linear_search(nums, target):
    """Search the specific element in the array"""
    n = len(nums)
    if n == 0:
        return -1
    
    for i in range(len(nums)):
        if target == nums[i]:
            return i
    else:
        return -1


if __name__=="__main__":
    nums = [-8, -3, 4, 2, 1, 3, 8, 9]

    target = 2

    result = linear_search(nums, target)

    print(result)