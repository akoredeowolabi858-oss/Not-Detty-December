
const sumFrequency = new Array(13).fill(0);

for (let counter = 1; counter <= 36000000; counter++) {
    const diceOneFace = 1 + Math.floor(Math.random() * 6);
    const diceTwoFace = 1 + Math.floor(Math.random() * 6);

    const sum = diceOneFace + diceTwoFace;
    sumFrequency[sum]++;
}

console.log("sum\tFrequency");

for (let index = 2; index < sumFrequency.length; index++) {
    console.log(`${index}\t${sumFrequency[index]}`);
}

