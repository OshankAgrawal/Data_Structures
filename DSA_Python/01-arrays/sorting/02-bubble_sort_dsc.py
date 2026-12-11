def bubble_sort(nums):
    """Sort the array in descending order"""
    n = len(nums)

    for i in range(n - 1):
        swapped = False
        for j in range(n - i - 1):
            if nums[j] < nums[j + 1]:
                nums[j], nums[j + 1] = nums[j + 1], nums[j]
                swapped = True

        # If no elements were swapped in this pass, the list is already sorted
        if not swapped:
            break

    return nums

if __name__=="__main__":

    nums = [2, 5, 8, 12, 16, 23, 38, 56, 72, -8, -3, 1, 2, 3, 4, 8, 9]

    result = bubble_sort(nums)
    print(result)