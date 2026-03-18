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
 * Calculate the area of a rectangle
 * 
 * @author Dave Rosenberg
 * @version 1.0.0 2020-05-20 Initial implementation with bug(s)
 * 
 * @author Trevor J Grafton
 * @version 1.1.0 2023-02-07 Fixed bug(s)
 */
public class AreaOfARectangle
    {

    /**
     * Calculate the area of a rectangle
     *
     * @param args
     *     -unused-
     */
    public static void main( final String[] args )
        {
        // local variables
        double length, width, area ;

        // get rectangle's dimensions from the user
        try ( Scanner input = new Scanner( System.in ) ; )
            {
            System.out.print( "Enter positive rectangle length: " ) ;
            length = input.nextDouble() ;
            System.out.print( "Enter positive rectangle width: " ) ;
            width = input.nextDouble() ;
            }

        // validate the dimensions are meaningful (positive, non-zero)
        //if ( ( length < 0.0 ) && ( width < 0.0 ) )
          if ( ( length <= 0.0 ) && ( width <= 0.0 ) )
            {
            System.out.println( "Invalid measurements!" ) ;
            return ;
            }

        // calculate and display the area
        area = length * width ;

        System.out.println( "The area is: " + area ) ;

        }   // end main()

    }   // end class AreaOfARectangle