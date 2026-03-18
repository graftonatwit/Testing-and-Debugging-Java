/* @formatter:off
 *
 * Dave Rosenberg
 * Comp 1000 - Computer Science I
 * Lab: Testing & debugging
 * Fall, 2023
 * 
 * Usage restrictions:
 * 
 * You may use this code for exploration, experimentation, and furthering your
 * learning for this course. You may not use this code for any other
 * assignments, in my course or elsewhere, without explicit permission, in
 * advance, from myself (and the instructor of any other course).
 * 
 * Further, you may not post (including in a public repository such as on github)
 * nor otherwise share this code with anyone other than current students in my 
 * sections of this course. Violation of these usage restrictions will be considered 
 * a violation of the Wentworth Institute of Technology Academic Honesty Policy.
 *
 * Do not remove this notice.
 *
 * @formatter:on
 */


package edu.wit.scds.cs1.lab03 ;

import java.util.Scanner ;

/**
 * Display whether a number is greater than 100
 * 
 * @author Dave Rosenberg
 * @version 1.0.0 2020-05-20 Initial implementation with bug(s)
 * 
 * @author Great Student
 * @version 1.1.0 2023-11-06 Fixed bug(s)
 */
public class GreaterThan100
    {

    /**
     * Display whether a number is greater than 100
     * 
     * @param args
     *     -unused-
     */
    public static void main( String[] args )
        {
        // local variable
        int i ;
        
        // get a number from the user
        try ( Scanner input = new Scanner( System.in ) ; )
            {
            System.out.print( "Enter a whole number: " ) ;
            i = input.nextInt() ;
            }

        // display the value and whether it's greater than 100
        System.out.println( "You entered " + i ) ;
        
        if ( i > 100 );
            {
            System.out.println( "It's greater than 100" ) ;
            }
            
        }   // end main()

    }   // end class GreaterThan100