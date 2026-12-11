def binary_search(nums, target):
    """Search the specific element in the sorted array"""
    n = len(nums)
    if n == 0:
        return -1

    left = 0
    right = len(nums) - 1

    while left <= right:
        mid = left + (right - left) // 2
        if nums[mid] == target:
            return mid
        elif nums[mid] < target:
            left = mid + 1
        else:
            right = mid - 1

    return -1


if __name__=="__main__":
    nums = [-8, -3, 1, 2, 3, 4, 8, 9]

    target = 4

    result = binary_search(nums, target)

    print(result)