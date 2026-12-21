
import random

sumFrequency = [0] * 13

for counter in range(1, 36000001):
    dice_one_face = random.randint(1, 6)
    dice_two_face = random.randint(1, 6)

    sum = dice_one_face + dice_two_face
    sumFrequency[sum] += 1

print("sum\tFrequency")

for index in range(2, len(sumFrequency)):
    print(f"{index}\t{sumFrequency[index]}")

