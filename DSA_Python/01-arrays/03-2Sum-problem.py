def two_sum_method1(nums, target):
    '''This is the naive approach which having the time complexity approx to n^2'''
    n = len(nums)
    for i in range(n):
        for j in range(i, n):
            if nums[i] + nums[j] == target and i!=j:
                return [i, j]

def two_sum_method2(nums, target):
    '''This approach is a simple brute force approach'''
    # 1. Create a copy of the array for preserving the actual indices
    temp = nums.copy()

    # 2. sort the array in ascending order
    nums.sort()

    # 3. Take two pointer first on left and second on right
    left = 0
    right = len(nums)-1

    # 4. Take the sum of both the element
    while left < right:
        currentSum = nums[left] + nums[right]

        # 4.1 if the sum is less than target move the left pointer to the right
        if currentSum < target:
            left += 1

        # 4.2 if the sum is greater then target move the right pointer to the left
        elif currentSum > target:
            right -= 1

        # 4.3 if the sum is equal to target return these two pointer as a list
        else:
            # 4.3.1 create an empty list for storing the final answer
            ans = []

            # 4.3.2 iterate the copy of the array and find the actual indices of the element
            for  i in range(len(temp)):
                if nums[left] == temp[i] or nums[right] == temp[i]:
                    ans.append(i)

            return ans 

def two_sum_method3(nums, target):
    '''This is the better approach using the dictonary'''
    dict = {}
    for i in range(len(nums)):
        remain = target - nums[i]
        if remain in dict:
            return [i, dict[remain]]
        else:
            dict[nums[i]] = i


if __name__ == "__main__":
    nums = [3,7,11,15,10]
    target = 17
    ans1 = two_sum_method1(nums, target)
    print(ans1)
    # ans1 = two_sum_method2(nums, target)
    # print(ans1)
    ans1 = two_sum_method3(nums, target)
    print(ans1)