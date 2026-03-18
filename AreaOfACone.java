/* @formatter:off
 *
 * 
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
 * Calculate the area of a cone.
 * 
 * @author Dave Rosenberg
 * @version 1.0.0 2020-05-20 Initial implementation with bug(s)
 * 
 * @author Trevor J Grafton
 * @version 1.1.0 2023-11-06 Fixed bug(s)
 */
public class AreaOfACone
    {

    /**
     * Calculate the area of a cone
     * 
     * @param args
     *     -unused-
     */
    public static void main( final String[] args )
        {
        // local variables
        double radius, height, volume ;

        // get the cone's dimensions from user
        try ( Scanner input = new Scanner( System.in ) ; )
            {
            System.out.print( "Enter the radius of the cone: " ) ;
            radius = input.nextDouble() ;
            System.out.print( "Enter the height of the cone: " ) ;
            height = input.nextDouble() ;
            }   // end get cone's dimensions
        
        // calculate and display the cone's volume
        //volume = ( 1 / 3 ) * Math.PI * radius * radius * height ;
          volume = ( 1.0 / 3.0 ) * Math.PI * radius * radius * height ;
        System.out.println( "The volume is: " + volume ) ;

        }   // end main()

    }   // end class AreaOfACone