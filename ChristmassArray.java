public class ChristmasSong {
    public static void main(String[] args) {
        String[] arrayOfDays = {"first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"};

        String[] arrayOfMethods = {"A partridge in a pear tree.","Two turtle doves,\nAnd a partridge in a pear tree.","Three French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Four calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Five gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Six geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Seven swans a-swimming,\nSix geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Eight maids a-milking,\nSeven swans a-swimming,\nSix geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Nine ladies dancing,\nEight maids a-milking,\nSeven swans a-swimming,\nSix geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.", "Ten lords a-leaping,\nNine ladies dancing,\nEight maids a-milking,\nSeven swans a-swimming,\nSix geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Eleven pipers piping,\nTen lords a-leaping,\nNine ladies dancing,\nEight maids a-milking,\nSeven swans a-swimming,\nSix geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree.","Twelve drummers drumming,\nEleven pipers piping,\nTen lords a-leaping,\nNine ladies dancing,\nEight maids a-milking,\nSeven swans a-swimming,\nSix geese a-laying,\nFive gold rings,\nFour calling birds,\nThree French hens,\nTwo turtle doves,\nAnd a partridge in a pear tree."
        };

        System.out.println("------------ 12 Days of Christmas by Korede ------------");
        System.out.println("God bless you as you listen\n");

        for (int daysCounter = 0; daysCounter < 12; daysCounter++) {
            System.out.printf("On the %s day of Christmas,\nmy true love sent to me\n\n",arrayOfDays[daysCounter]);
            System.out.println(arrayOfMethods[daysCounter]);
            System.out.println("_____________________________________________");
        }
    }
}

