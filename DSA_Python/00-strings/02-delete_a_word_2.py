# Question: - we have to delete a word i.e. 'first' which occur 3rd time

text = "This is first string of the first line of the first paragraph of first chapter."

# 1. convert to list
lst = text.split()

# 2. Iterate on list
count = 0
for i in range(len(lst)):
    if lst[i] == 'first':
        count+=1
        # 3. find the target
        if count == 3:
            # 4. Perform the action
            lst.pop(i)
            break


# 5. join the list
str = " ".join(lst)

# 6. print result
print(f"Input string: {text}")
print(f"Output string: {str}")