#divide by zero Python 
numbers = [10, 0, 5]
for n in numbers:
    if n == 0:
        print("Cannot divide by zero.") #catches errors
    else:
        result = 100 / n
        print(f"100 / {n} = {result}")
