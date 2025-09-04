import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //java types
        //variables - must be initialized before use
        //convention is to use camelCase

        //the primitive types:
        byte myByte = 127; //256 values -128 through 127
        short myShort = 32767; //2 bytes, -32768 to 23767
        int myInt = 2147483647; //4 bytes
        long myLong = 9223372036854775807L; //8 bytes
        float myFloat = 3.14f; //4 bytes
        double myDouble = 3.141592653589793; //8 bytes ~15 decimal digits
        char myChar = 'A'; //2 bytes -use single quotes
        boolean myBool = true; //1 bit

        int anIntIllUse; //declaration WITHOUT initialization
        System.out.println(anIntIllUse); //cannout use without initialization


        //String is NOT a primitive type
        String myString = "This is my string";

        //demonstrate reference type
        Point myPoint = new Point (3, 4);
        Point myOtherPoint = myPoint;
        myPoint.x = 67;
        System.out.println(myOtherPoint);

        //srings are weird about this
        String myOtherString = myString;
        myString = "New values"; //same as new string("New Values")
        System.out.println(myOtherString);

        //string functions
        //length:
        System.out.println(myString.length());
        //casting
        System.out.println(myString.toUpperCase());

        //escape sequences
        // c:\Users\klins

    }
}