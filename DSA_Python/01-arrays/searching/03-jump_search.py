import math

def jump_search(nums, target):
    """Search the specific element in a sorted array"""
    n = len(nums)
    if n == 0:
        return -1

    step = int(math.sqrt(n))
    left = 0
    right = 0

    # 1. Jump forward while right is within bounds and value is less than target
    while right < n - 1 and nums[right] < target:
        left = right
        right = min(right + step, n - 1)  # Clamp right so it never goes out of bounds

    # 2. Linear search from left to right (inclusive)
    for i in range(left, right + 1):
        if nums[i] == target:
            return i

    return -1


if __name__ == "__main__":
    nums = [2, 5, 8, 12, 16, 23, 38, 56, 72]

    print(jump_search(nums, 23))   # Output: 5
    print(jump_search(nums, 72))   # Output: 8
    print(jump_search(nums, 100))  # Output: -1
    print(jump_search(nums, 1))    # Output: -1