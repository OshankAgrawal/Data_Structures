def quick_sort(nums, left, right):
    """Sort the array in ascending order"""
    if left < right:
        partition_pos = partition(nums, left, right)
        quick_sort(nums, left, partition_pos - 1)
        quick_sort(nums, partition_pos + 1, right)
    return nums


def partition(nums, left, right):
    i = left
    j = right - 1
    pivot = nums[right]

    while i < j:
        while i < right and nums[i] <= pivot:  # <= prevents infinite loop on duplicates
            i += 1

        while j > left and nums[j] > pivot:
            j -= 1

        if i < j:
            nums[i], nums[j] = nums[j], nums[i]

    if nums[i] > pivot:
        nums[i], nums[right] = nums[right], nums[i]

    return i


if __name__ == "__main__":
    n = input()
    nums = [int(x.strip()) for x in n.split(",") if x.strip()]
    result = quick_sort(nums, 0, len(nums) - 1)
    print(result)