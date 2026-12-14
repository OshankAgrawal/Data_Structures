def merge_sort(nums, left, right):
    """Sort the array in ascending order"""
    if left < right:
        middle = left + (right - left) // 2

        merge_sort(nums, left, middle)
        merge_sort(nums, middle + 1, right)

        merge(nums, left, middle, right)

    return nums


def merge(nums, left, middle, right):
    length1 = middle - left + 1
    length2 = right - middle

    left_segment = [0] * length1
    right_segment = [0] * length2

    for i in range(length1):
        left_segment[i] = nums[left + i]

    for i in range(length2):
        right_segment[i] = nums[middle + i + 1]  # Fixed: right_segment instead of right

    i = 0
    j = 0
    current_idx = left  # Fixed: start at left, not 0

    while i < length1 and j < length2:
        if left_segment[i] <= right_segment[j]:  # <= preserves stability
            nums[current_idx] = left_segment[i]
            i += 1
        else:
            nums[current_idx] = right_segment[j]
            j += 1

        current_idx += 1

    while i < length1:
        nums[current_idx] = left_segment[i]  # Fixed: left_segment[i] instead of i
        i += 1
        current_idx += 1

    while j < length2:
        nums[current_idx] = right_segment[j]
        j += 1  # Fixed: increment j instead of decrementing
        current_idx += 1


if __name__ == "__main__":
    n = input()
    nums = [int(x.strip()) for x in n.split(",") if x.strip()]
    result = merge_sort(nums, 0, len(nums) - 1)
    print(result)