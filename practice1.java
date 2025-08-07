/// This includes
/*
* comment
* strings
* int
* datatypes (with size)
*** primitive
*** non-primitive
* strings
*** concatenation
* */

public class practice1 {
    public static void main(String[] args) {
        System.out.println("Hello world");
        // single line comment
        /* multi line comment */

        /* Multi line comment (hit enter here)
         * this is the 1st point
         * this is the 2nd point. */
//*************************************************************
        // Strings and int
        String name = "harshit";
        String location = "buti more"; // String hello = 'bruh'; WRONG
        int a = 23;

//*************************************************************
        // Datatypes - Primitive and non-primitive

        // 1. Primitive Datatypes
        /// [datatype] - [size in bytes]
        /*
         * byte - 1 [-128 to 127]
         * short - 2
         * int - 4
         * long - 8
         * float - 4
         * double - 8
         * char - 2
         * boolean - 1 [true/false]
         */

        byte age = 21;
        int phone = 1234567890; // int phone = 12345678900 WRONG
        long phone2 = 12345678900L; // long phone2 = 12345678900; WRONG
        float pi = 3.14F; // float pi = 3.14 WRONG
        char letter = '@'; // char letter2 = "@"; WRONG
        boolean isAdult = true;

        // 2. Non-Primitive Datatypes
        // string is a non-primitive datatypes
        // * non-primitive datatypes has got some features. for ex: getting to know the length of string.
        // * non-primitive datatypes do not have a fixed size of memory unlike primitive. for ex: String can store as many letters unless memory is exhausted.

        String name2 = "Harshit"; // String name2 = new String("Harshit"); THIS IS CORRECT TOO BUT FOR STRING "NEW" KEYWORD IS NOT MANDATORY
        System.out.println(name2.length());

//*************************************************************
        // Strings - detail

        /// concatenate
        String nameA = "Harshit";
        String nameB = "Abhimanyu";
        String nameC = nameA + " and " + nameB;
        System.out.println(nameC + " <- these 3 words are concatenated.");

        // https://youtu.be/UmnCZ7-9yDY?si=dsa5-xrIoTmKBonm&t=1505
    }
}
