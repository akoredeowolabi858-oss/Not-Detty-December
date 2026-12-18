
def firstDay():
    return "A partridge in a pear tree."


def secondDay():
    song = "\nTwo turtle doves,\nAnd "
    return song + firstDay()


def thirdDay():
    song = "\nThree French hens,"
    return song + secondDay()


def fourthDay():
    song = "\nFour calling birds,"
    return song + thirdDay()


def fifthDay():
    song = "\nFive gold rings,"
    return song + fourthDay()


def sixthDay():
    song = "\nSix geese a-laying,"
    return song + fifthDay()


def seventhDay():
    song = "\nSeven swans a-swimming,"
    return song + sixthDay()


def eighthDay():
    song = "\nEight maids a-milking,"
    return song + seventhDay()


def ninthDay():
    song = "\nNine ladies dancing,"
    return song + eighthDay()


def tenthDay():
    song = "\nTen lords a-leaping,"
    return song + ninthDay()


def eleventhDay():
    song = "\nEleven pipers piping,"
    return song + tenthDay()


def twelfthDay():
    song = "\nTwelve drummers drumming,"
    return song + eleventhDay()


arrayOfDays = ["first", "second", "third", "fourth","fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"]

arrayOfFunction = [firstDay(), secondDay(), thirdDay(), fourthDay(),fifthDay(), sixthDay(), seventhDay(), eighthDay(), ninthDay(), tenthDay(), eleventhDay(), twelfthDay()]

print("------------ 12 Days of Christmas by Korede ------------")
print("God bless you as you listen\n")

for daysCounter in range(12):
    print(f"On the {arrayOfDays[daysCounter]} day of Christmas,")
    print("my true love sent to me\n")
    print(arrayOfFunction[daysCounter])
    print("_____________________________________________")

