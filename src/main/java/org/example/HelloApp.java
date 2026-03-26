package org.example;

/**
 * Hello world!
 *
 */
public class HelloApp
{
    public static void main( String[] args )
    {
        if (args.length > 0) {
            String name = "World";
            System.out.println("Hello " + name + "!");
        }
        else {
            System.out.println("Hello!");
        }
    }

}