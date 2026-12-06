function Sorting(numbers) {
    for (let index = 0; index < numbers.length; index++) {
        for (let count = 1; count <= numbers.length - 1; count++) {
            if (numbers[count - 1] > numbers[count]) {
                let temp = numbers[count];
                numbers[count] = numbers[count - 1];
                numbers[count - 1] = temp;
            }
        }
    }
    return numbers;
}

function mergeArray(firstArray, secondArray) {
    firstArray = Sorting(firstArray);
    secondArray = Sorting(secondArray);

    let newArray = new Array(firstArray.length + secondArray.length);
    let newArrayIndex = 0;

    for (let index = 0; index < firstArray.length; index++) {
        newArray[newArrayIndex] = firstArray[index];
        newArrayIndex++;
    }

    for (let index = 0; index < secondArray.length; index++) {
        newArray[newArrayIndex] = secondArray[index];
        newArrayIndex++;
    }

    newArray = Sorting(newArray);
    return newArray;
}

// Example usage
let numbers1 = [3,6,44,2,9];
let numbers2 =[7,4,2,11,3,8];
console.log(mergeArray(numbers1,  numbers2));

