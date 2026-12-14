def selection_sort(nums):
    """Sort the array in descending  order"""

    n = len(nums)

    for i in range(n - 1):
        min_index = i
        for j in range(i + 1, n):
            if nums[min_index] < nums[j]:
                min_index = j

        if min_index != i:
            nums[min_index], nums[i] = nums[i], nums[min_index]

    return nums
    

if __name__=="__main__":
    # nums = [2, 5, 8, 12, 16, 23, 38, 56, 72, -8, -3, 1, 2, 3, 4, 8, 9]
    n = input()
    nums = [int(x) for x in n.split(", ")]
    result = selection_sort(nums)
    print(result)