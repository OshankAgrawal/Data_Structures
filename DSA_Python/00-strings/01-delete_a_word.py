## Question: - we have to delete a word i.e. 'is' which occurance is one in the string.

text = "This is first string of the first line of the first paragraph."

lst = text.split()

lst.remove('is')

str = " ".join(lst)

print(f"Input string: {text}")
print(f"Output string: {str}")