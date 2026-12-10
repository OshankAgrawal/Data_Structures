# Question: - we have to delete a word i.e. 'first' which occur 3rd time without using list

text = "This is first string of the first line of the first paragraph of first chapter."

# 1. Iterate on string with find() to get the target
count = 0
a = 0
while text.find('first', a, len(text)):

    a = text.find('first', a, len(text))
    count += 1
    a += 5
    if count == 3:
        # 2. perform the action using slicing
        str = text[:a-5] + text[a:]
        break

# 3. print result
print(f"Input string: {text}")
print(f"Output string: {str}")