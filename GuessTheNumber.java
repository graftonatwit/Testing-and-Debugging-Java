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
 * Guess the number game
 * 
 * @author Dave Rosenberg
 * @version 1.0.0 2020-05-20 Initial implementation with bug(s)
 * 
 * @author Trevor J Grafton
 * @version 1.1.0 2023-11-06 Fixed bug(s)
 */
public class GuessTheNumber
    {

    /**
     * Guess the number game
     * 
     * @param args
     *     -unused-
     */
    public static void main( final String[] args )
        {
        // local variables
        final int answer = 3 ;
        int guess ;

        // get a guess from the user
        try ( Scanner input = new Scanner( System.in ) ; )
            {
            System.out.print( "Pick a number between 1 and 10 inclusive: " ) ;
            guess = input.nextInt() ;
            }

        // check the user's guess for 'in valid range'
        //if ( ( guess <= 1 ) || ( guess >= 10 ) )
        if ( ( guess >= 1 ) || ( guess <= 10 ) )
            {
            System.out.println( "Invalid guess!" ) ;
            return ;
            }

        // check if the user guessed correctly
        if ( guess == answer )
            {
            System.out.println( "Wrong! Try again." ) ;
            }
        else
            {
            System.out.println( "You got it!" ) ;
            }

        }   // end main()

    }   // end class GuessTheNumber