def insertion_sort(nums):
    """sort the array in descending order"""

    n = len(nums)

    for i in range(1, n):
        key = nums[i]
        j = i - 1

        while j >= 0 and key > nums[j]:
            nums[j + 1] = nums[j]
            j -= 1

        nums[j + 1] = key

    return nums

if __name__ == "__main__":
    n = input()
    nums = [int(x) for x in n.split(", ")]
    result = insertion_sort(nums)
    print(result)