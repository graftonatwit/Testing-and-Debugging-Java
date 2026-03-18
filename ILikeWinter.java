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
 * Display a message based on the season
 * 
 * @author Dave Rosenberg
 * @version 1.0.0 2020-05-20 Initial implementation with bug(s)
 * 
 * @author Trevor J Grafton
 * @version 1.1.0 2023-11-06 Fixed bug(s)
 */
public class ILikeWinter
    {

    /**
     * Display a message based on the season
     * 
     * @param args
     *     -unused-
     */
    public static void main( String[] args )
        {
        // local variable
        boolean isWinter ;
        
        // get a number from the user
        try ( Scanner input = new Scanner( System.in ) ; )
            {
            System.out.print( "Is it winter [y or n]? " ) ;
            isWinter = input.next().toLowerCase().charAt( 0 ) == 'y' ;
            }

       
        // display a message about how I feel about cold weather
        
        //if ( isWinter = true )
        if ( isWinter == true )
            {
            System.out.println( "brrr!" ) ;
            }
        else
            {
            System.out.println( "nice and warm" ) ;
            }
            
        }   // end main()

    }   // end class ILikeWinter