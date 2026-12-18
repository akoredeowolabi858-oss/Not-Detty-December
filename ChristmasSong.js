
function firstDay() {
    return "A partridge in a pear tree.";
}

function secondDay() {
    let song = "\nTwo turtle doves,\nAnd ";
    return song + firstDay();
}

function thirdDay() {
    let song = "\nThree French hens,";
    return song + secondDay();
}

function fourthDay() {
    let song = "\nFour calling birds,";
    return song + thirdDay();
}

function fifthDay() {
    let song = "\nFive gold rings,";
    return song + fourthDay();
}

function sixthDay() {
    let song = "\nSix geese a-laying,";
    return song + fifthDay();
}

function seventhDay() {
    let song = "\nSeven swans a-swimming,";
    return song + sixthDay();
}

function eighthDay() {
    let song = "\nEight maids a-milking,";
    return song + seventhDay();
}

function ninthDay() {
    let song = "\nNine ladies dancing,";
    return song + eighthDay();
}

function tenthDay() {
    let song = "\nTen lords a-leaping,";
    return song + ninthDay();
}

function eleventhDay() {
    let song = "\nEleven pipers piping,";
    return song + tenthDay();
}

function twelfthDay() {
    let song = "\nTwelve drummers drumming,";
    return song + eleventhDay();
}

let arrayOfDays = [
    "first", "second", "third", "fourth",
    "fifth", "sixth", "seventh", "eighth",
    "ninth", "tenth", "eleventh", "twelfth"
];

let arrayOfFunction = [
    firstDay(), secondDay(), thirdDay(), fourthDay(),
    fifthDay(), sixthDay(), seventhDay(), eighthDay(),
    ninthDay(), tenthDay(), eleventhDay(), twelfthDay()
];

console.log("------------ 12 Days of Christmas by Korede ------------");
console.log("God bless you as you listen\n");

for (let daysCounter = 0; daysCounter < 12; daysCounter++) {
    console.log(`On the ${arrayOfDays[daysCounter]} day of Christmas,`);
    console.log("my true love sent to me\n");
    console.log(arrayOfFunction[daysCounter]);
    console.log("_____________________________________________");
}

