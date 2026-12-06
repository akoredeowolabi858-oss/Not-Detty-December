def Sorting(numbers):
    for index in range(len(numbers)):
        for count in range(1, len(numbers)):
            if numbers[count - 1] > numbers[count]:
                temp = numbers[count]
                numbers[count] = numbers[count - 1]
                numbers[count - 1] = temp

    return numbers


def mergeArray(firstArray, secondArray):
    firstArray = Sorting(firstArray)
    secondArray = Sorting(secondArray)

    newArray = (len(firstArray) + len(secondArray))
    newArrayIndex = 0

    for index in range(len(firstArray)):
        newArray[newArrayIndex] = firstArray[index]
        newArrayIndex += 1

    for index in range(len(secondArray)):
        newArray[newArrayIndex] = secondArray[index]
        newArrayIndex += 1

    newArray = Sorting(newArray)
    return newArray


numbers1 = [3, 6, 44, 2, 9]
numbers2 = [7, 4, 2, 11, 3, 8]
print(mergeArray(numbers1, numbers2))

