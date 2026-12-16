package de.ea234.aoc2017.infi;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * <pre>
 * 
 * ---- Robots will eat your job ----
 * https://aoc.infi.nl/2017
 * 
 * At Infi, we don't like repetitive work, so this year we're trying to automate some
 * time-consuming tasks. That's why we've built delivery robots to distribute the Christmas
 * presents, allowing us to focus entirely on committing code and attending Christmas parties.
 * 
 * Unfortunately, we're only at release 0.9, because we've discovered that multiple robots 
 * can sometimes end up in the same location, which is obviously not very efficient.
 * 
 * We need to fix this quickly by determining how often this situation occurs, because
 * the 25th is almost here! Can you help?
 * 
 * To help with debugging, we've made some log files available. They are stored in
 * the following format:
 * 
 * [sx1,sy1][sx2,sy2](x1,y1)(x2,y2)(x1,y1)
 * 
 * First, the starting positions of the robots are listed in square brackets.
 * 
 * Note: Scalability is important, so the number of robots can vary!
 * 
 * The log then contains the movements performed by the robots, in the same order
 * in which the robots were defined.
 * 
 * Example
 * 
 * [0,0][1,1](1,0)(0,-1)(0,1)(-1,0)(-1,0)(0,1)(0,-1)(1,0)
 * 
 * - Robot 1 starts at position 0,0.
 * - Robot 2 starts at position 1,1.
 * - Robot 1 moves to 1,0 (0,0 + 1,0).
 * - Robot 2 moves to 1,0 (1,1 + 0,-1).
 * OOPS! We have a collision!
 * - Robot 1 moves to 1,1 (1,0 + 0,1).
 * - Robot 2 moves to 0,0 (1,0 + -1,0).
 * - Robot 1 moves to 0,1 (1,1 + -1,0).
 * - Robot 2 moves to 0,1 (0,0 + 0,1).
 * OUCH! Another collision!
 * - Robot 1 moves to 0,0 (0,1 + 0,-1).
 * - Robot 2 moves to 1,1 (0,1 + 1,0).
 * 
 * In this example, the robots end up at the same location twice.
 * 
 * Can you calculate how many times this happens for the following log file?
 *
 * ---- Part 2 ----
 * Breaking news: We have spotted a pattern!
 * 
 * This is very strange: while digging through the logs, we discovered an unusual
 * pattern in the robots' movements. It seems that the robots are smarter than we 
 * thought and have created a pattern during their operations that we hadn't noticed 
 * before. This could be the AI we've been looking for: can you find the 
 * hidden message?
 * 
 * 
 * - Only take the not visited locations
 * - Try to seperate the resulting map to a pattern
 *      - combine upper half with the lower half
 *      - Try fixed letter heights
 *
 * -------------------------------------------------------------------------------------
 * Move Nr      1 - Instruction 1,0        - Robot 1  1,0          - Robot 2  1,0        
 * Move Nr      2 - Instruction 0,-1       - Robot 1  1,0          - Robot 2  1,0        
 * Move Nr      2 - Collision at 1,0
 * Move Nr      3 - Instruction 0,1        - Robot 1  1,1          - Robot 2  1,1        
 * Move Nr      4 - Instruction -1,0       - Robot 1  1,1          - Robot 2  1,1        
 * Move Nr      5 - Instruction -1,0       - Robot 1  0,1          - Robot 2  0,1        
 * Move Nr      6 - Instruction 0,1        - Robot 1  0,1          - Robot 2  0,1        
 * Move Nr      6 - Collision at 0,1
 * Move Nr      7 - Instruction 0,-1       - Robot 1  0,0          - Robot 2  0,0        
 * Move Nr      8 - Instruction 1,0        - Robot 1  0,0          - Robot 2  0,0        
 * 
 * Move Count 7
 * 
 * Result Part 1: 2
 * 
 * *   *   .
 * Move Nr     22 - Collision at 7,19
 * Move Nr     32 - Collision at 42,27
 * Move Nr     44 - Collision at 0,9
 * ...
 * Move Nr  10286 - Collision at 44,28
 * Move Nr  10312 - Collision at 0,22
 * Move Nr  10338 - Collision at 13,27
 * Move Nr  10348 - Collision at 21,22
 * 
 * Move Count 10347
 * 
 * Result Part 1: 540
 * 
 * *****.**********************   ****************************   .....#......................
 * ****************************   ****************************   ............................
 * **.*************************   ****.***********************   ..#.#.......................
 * ****************************   ***.*********************.**   ...#.....................#..
 * ***.************************   ****************************   ...#........................
 * ****************************   ********************.*******   ....................#.......
 * ******************.*********   ****************************   ..................#.........
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * *******.********************   ****************************   .......#....................
 * ****************************   ****************************   ............................
 * ****************************   ***********.*.**.***********   ...........#.#..#...........
 * ****************************   ****************************   ............................
 * *****************.**********   *************.**************   .............#...#..........
 * ******************.*********   ***********************.****   ..................#....#....
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * *******************.*******.   ****************************   ...................#.......#
 * ****************************   ****.*********.*************   ....#.........#.............
 * ****************************   ********************.*******   ....................#.......
 * ***********************.****   ****************************   .......................#....
 * ******.*********************   ****************************   ......#.....................
 * ****************************   *.*************************.   .#.........................#
 * **************************.*   ****************************   ..........................#.
 * ****************************   *************************.**   .........................#..
 * ****************************   *************.**************   .............#..............
 * **********.*****.*****.*****   ****************************   ..........#.....#.....#.....
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * **********************.****.   ****************************   ......................#....#
 * ******************.*********   *************.**************   .............#....#.........
 * ******.*****.*****.*********   *****.**********************   .....##.....#.....#.........
 * ****************.********.**   ****************************   ................#........#..
 * ***********.****************   ****************************   ...........#................
 * ****.***************.*******   ******.******************.**   ....#.#.............#....#..
 * ************.***************   ****.***********************   ....#.......#...............
 * ************************.***   *******************.********   ...................#....#...
 * *************.**************   ****************.***********   .............#..#...........
 * ****************************   ****************************   ............................
 * ***.************************   ****************************   ...#........................
 * ****************************   ***************.***.********   ...............#...#........
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * ****************************   ****************************   ............................
 * 
 * </pre>
 */
public class AOC2017_RobotsWillEatYourJob
{
  private static Properties map_grid    = null;

  private static int        grid_height = -1;

  private static int        grid_width  = -1;

  public static void main( String[] args )
  {
    calculate01( "[0,0][1,1](1,0)(0,-1)(0,1)(-1,0)(-1,0)(0,1)(0,-1)(1,0)", true );

    calculate01( getListProd(), false );

    System.exit( 0 );
  }

  private static void calculate01( String pString, boolean pKnzDebug )
  {
    map_grid = new Properties();

    /*
     * Search the first opening bracket for the move instructions
     */
    int robot_init_index_end = pString.indexOf( "(" );

    /*
     * Search the first closing square bracket for the first robot
     */
    int robot_split = pString.indexOf( ']' );

    /*
     * Create an array with both robots.
     * Initialize them with the according substrings for the starting position.
     */
    Robot[] ro_arr = { new Robot( 1, pString.substring( 0, robot_split + 1 ) ), new Robot( 2, pString.substring( robot_split + 1, robot_init_index_end ) ) };

    /*
     * Ensure that a valid delimiter string ")(" is always present.
     */
    String robot_moves = ")" + pString.substring( robot_init_index_end ) + "(";

    /*
     * Create the string list for the robot move instructions
     */
    List< String > move_instruction_list = Arrays.stream( robot_moves.split( "\\)\\(" ) ).map( String::trim ).collect( Collectors.toList() );

    /*
     * Variable to store the collision count
     */
    int result_part_1 = 0;

    /*
     * Index for the robot, who will receive the move instruction
     */
    int robot_to_move = 0;

    /*
     * Index in the move instructions
     */
    int cur_index = 1;

    /*
     * Loop over all move instructions
     */
    while ( cur_index < move_instruction_list.size() )
    {
      /*
       * Only comsume non blank lines
       */
      if ( !move_instruction_list.get( cur_index ).isBlank() )
      {
        /*
         * Feed the move instruction to the current move robot
         */
        ro_arr[ robot_to_move ].doMove( move_instruction_list.get( cur_index ) );

        /*
         * Do some debug info
         */
        if ( pKnzDebug )
        {
          wl( String.format( "Move Nr %6d - Instruction %-10s - Robot 1  %-11s  - Robot 2  %-11s", cur_index, move_instruction_list.get( cur_index ), ro_arr[ 0 ].getPosition(), ro_arr[ 0 ].getPosition() ) );
        }

        /*
         * Check for a collision between the robots
         */
        if ( ro_arr[ 0 ].checkCollision( ro_arr[ 1 ] ) )
        {
          wl( String.format( "Move Nr %6d - Collision at %s", cur_index, ro_arr[ robot_to_move ].getPosition() ) );

          /*
           * If there was a collision, increase the collision counter.
           */
          result_part_1++;
        }

        /*
         * Toggle the robot to move index
         */
        robot_to_move = robot_to_move == 0 ? 1 : 0;
      }

      /*
       * Increase the index for the next move instruction
       */
      cur_index++;
    }

    wl( "" );
    wl( "Move Count " + ( move_instruction_list.size() - 2 ) );
    wl( "" );
    wl( "Result Part 1: " + result_part_1 );
    wl( "" );

    /*
     * For part 2 get the debug maps for each robot and the combined debug map
     */
    wl( combineStrings( combineStrings( getMapDebug( 1 ), getMapDebug( 2 ) ), getMapDebugBoth() ) );
  }

  private static class Robot
  {
    private int robot_nr = 0;

    private int cur_row  = 0;

    private int cur_col  = 0;

    public Robot( int pRobotNr, String pInstruction )
    {
      robot_nr = pRobotNr;

      int index_split = pInstruction.indexOf( ',' );

      cur_row = Integer.valueOf( pInstruction.substring( 1, index_split ).trim() );

      cur_col = Integer.valueOf( pInstruction.substring( index_split + 1, pInstruction.length() - 1 ).trim() );
    }

    private void doMove( String pInstruction )
    {
      int index_split = pInstruction.indexOf( ',' );

      int delta_row = Integer.valueOf( pInstruction.substring( 0, index_split ).trim() );

      int delta_col = Integer.valueOf( pInstruction.substring( index_split + 1 ).trim() );

      cur_row += delta_row;
      cur_col += delta_col;

      /*
       * Store the visited location in the map (Part 2)
       */
      setMapChar( robot_nr, cur_row, cur_col, '*' );
    }

    public boolean checkCollision( Robot pRobot )
    {
      return ( ( this.getRow() == pRobot.getRow() ) && ( this.getCol() == pRobot.getCol() ) );
    }

    private int getRow()
    {
      return cur_row;
    }

    private int getCol()
    {
      return cur_col;
    }

    private String getPosition()
    {
      return String.format( "%d,%d", cur_row, cur_col );
    }

    public String toString()
    {
      return String.format( "Robot Nr %1d - Row %5d - Col %5d ", robot_nr, cur_row, cur_col );
    }
  }

  private static void setMapChar( int pRobot, int pRow, int pCol, char pChar )
  {
    if ( pRow > grid_height ) grid_height = pRow;
    if ( pCol > grid_width  ) grid_width  = pCol;

    map_grid.setProperty( "Robot" + pRobot + "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getMapChar( int pRobot, int pRow, int pCol )
  {
    return map_grid.getProperty( "Robot" + pRobot + "R" + pRow + "C" + pCol, "." ).charAt( 0 );
  }

  private static String getMapDebug( int pRobot )
  {
    StringBuilder debug_map = new StringBuilder();

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
      {
        debug_map.append( getMapChar( pRobot, cur_row, cur_col ) );
      }

      debug_map.append( "\n" );
    }

    return debug_map.toString();
  }

  private static String getMapDebugBoth()
  {
    StringBuilder debug_map = new StringBuilder();

    for ( int cur_row = 0; cur_row < grid_height; cur_row++ )
    {
      for ( int cur_col = 0; cur_col < grid_width; cur_col++ )
      {
        /*
         * Only show non visited locations ... 
         */
        char robot_1_char = getMapChar( 1, cur_row, cur_col );
        char robot_2_char = getMapChar( 2, cur_row, cur_col );

        if ( ( robot_1_char == '.' ) || ( robot_2_char == '.' ) )
        {
          debug_map.append( "#" );
        }
        else
        {
          debug_map.append( "." );
        }

      }

      debug_map.append( "\n" );
    }

    return debug_map.toString();
  }

  private static String combineStrings( String pString1, String pString2 )
  {
    String[] lines1 = pString1 != null ? pString1.split( "\r?\n" ) : new String[ 0 ];

    String[] lines2 = pString2 != null ? pString2.split( "\r?\n" ) : new String[ 0 ];

    int max_lines = Math.max( lines1.length, lines2.length );

    StringBuilder string_builder = new StringBuilder();

    for ( int line_index = 0; line_index < max_lines; line_index++ )
    {
      String str_a = line_index < lines1.length ? lines1[ line_index ] : "";

      String str_b = line_index < lines2.length ? lines2[ line_index ] : "";

      string_builder.append( str_a ).append( "   " ).append( str_b );

      if ( line_index < max_lines - 1 )
      {
        string_builder.append( "\n" );
      }
    }

    return string_builder.toString();
  }

  private static String getListProd()
  {
    List< String > string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__infi_challenge_input.txt";

    try
    {
      string_array = Files.readAllLines( Path.of( datei_input ) );
    }
    catch ( IOException e )
    {
      e.printStackTrace();
    }

    return string_array.get( 0 );
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }
}

/*
 * Move Nr     22 - Collision at 7,19
 * Move Nr     32 - Collision at 42,27
 * Move Nr     44 - Collision at 0,9
 * Move Nr     56 - Collision at 0,13
 * Move Nr     80 - Collision at 31,13
 * Move Nr     98 - Collision at 44,24
 * Move Nr    122 - Collision at 7,22
 * Move Nr    148 - Collision at 22,24
 * Move Nr    164 - Collision at 44,19
 * Move Nr    178 - Collision at 33,8
 * Move Nr    192 - Collision at 43,15
 * Move Nr    212 - Collision at 14,9
 * Move Nr    232 - Collision at 3,21
 * Move Nr    250 - Collision at 1,24
 * Move Nr    276 - Collision at 7,12
 * Move Nr    298 - Collision at 3,8
 * Move Nr    308 - Collision at 30,26
 * Move Nr    324 - Collision at 29,5
 * Move Nr    350 - Collision at 45,18
 * Move Nr    364 - Collision at 33,3
 * Move Nr    388 - Collision at 2,17
 * Move Nr    408 - Collision at 43,2
 * Move Nr    420 - Collision at 8,28
 * Move Nr    446 - Collision at 3,18
 * Move Nr    464 - Collision at 7,13
 * Move Nr    488 - Collision at 0,10
 * Move Nr    506 - Collision at 46,17
 * Move Nr    534 - Collision at 43,1
 * Move Nr    544 - Collision at 28,14
 * Move Nr    572 - Collision at 1,17
 * Move Nr    592 - Collision at 19,10
 * Move Nr    620 - Collision at 4,24
 * Move Nr    644 - Collision at 18,8
 * Move Nr    670 - Collision at 29,11
 * Move Nr    682 - Collision at 7,20
 * Move Nr    706 - Collision at 45,4
 * Move Nr    732 - Collision at 46,15
 * Move Nr    742 - Collision at 38,2
 * Move Nr    764 - Collision at 3,19
 * Move Nr    788 - Collision at 23,14
 * Move Nr    802 - Collision at 0,15
 * Move Nr    814 - Collision at 15,7
 * Move Nr    836 - Collision at 46,26
 * Move Nr    848 - Collision at 35,1
 * Move Nr    868 - Collision at 2,11
 * Move Nr    890 - Collision at 30,14
 * Move Nr    916 - Collision at 15,25
 * Move Nr    942 - Collision at 22,13
 * Move Nr    968 - Collision at 43,22
 * Move Nr    988 - Collision at 21,12
 * Move Nr   1002 - Collision at 37,3
 * Move Nr   1014 - Collision at 34,10
 * Move Nr   1042 - Collision at 28,10
 * Move Nr   1056 - Collision at 33,26
 * Move Nr   1084 - Collision at 2,28
 * Move Nr   1112 - Collision at 21,15
 * Move Nr   1134 - Collision at 33,24
 * Move Nr   1146 - Collision at 38,8
 * Move Nr   1172 - Collision at 44,16
 * Move Nr   1186 - Collision at 42,25
 * Move Nr   1206 - Collision at 45,12
 * Move Nr   1226 - Collision at 21,20
 * Move Nr   1254 - Collision at 45,9
 * Move Nr   1264 - Collision at 24,17
 * Move Nr   1288 - Collision at 2,9
 * Move Nr   1302 - Collision at 39,26
 * Move Nr   1312 - Collision at 1,15
 * Move Nr   1336 - Collision at 31,2
 * Move Nr   1364 - Collision at 45,13
 * Move Nr   1392 - Collision at 14,25
 * Move Nr   1412 - Collision at 9,15
 * Move Nr   1430 - Collision at 43,20
 * Move Nr   1452 - Collision at 29,3
 * Move Nr   1470 - Collision at 30,12
 * Move Nr   1486 - Collision at 21,18
 * Move Nr   1504 - Collision at 42,11
 * Move Nr   1528 - Collision at 43,16
 * Move Nr   1556 - Collision at 28,20
 * Move Nr   1578 - Collision at 0,18
 * Move Nr   1598 - Collision at 30,15
 * Move Nr   1626 - Collision at 31,10
 * Move Nr   1648 - Collision at 32,4
 * Move Nr   1670 - Collision at 46,11
 * Move Nr   1698 - Collision at 2,14
 * Move Nr   1710 - Collision at 39,9
 * Move Nr   1734 - Collision at 32,8
 * Move Nr   1762 - Collision at 7,14
 * Move Nr   1772 - Collision at 32,5
 * Move Nr   1792 - Collision at 2,15
 * Move Nr   1806 - Collision at 41,10
 * Move Nr   1830 - Collision at 21,10
 * Move Nr   1858 - Collision at 19,24
 * Move Nr   1868 - Collision at 44,3
 * Move Nr   1880 - Collision at 20,28
 * Move Nr   1902 - Collision at 29,15
 * Move Nr   1918 - Collision at 9,28
 * Move Nr   1942 - Collision at 22,26
 * Move Nr   1960 - Collision at 31,17
 * Move Nr   1988 - Collision at 23,13
 * Move Nr   2008 - Collision at 29,13
 * Move Nr   2020 - Collision at 31,19
 * Move Nr   2046 - Collision at 35,2
 * Move Nr   2056 - Collision at 7,10
 * Move Nr   2082 - Collision at 2,13
 * Move Nr   2100 - Collision at 8,10
 * Move Nr   2114 - Collision at 3,10
 * Move Nr   2126 - Collision at 20,26
 * Move Nr   2148 - Collision at 45,11
 * Move Nr   2176 - Collision at 27,28
 * Move Nr   2190 - Collision at 7,28
 * Move Nr   2210 - Collision at 30,1
 * Move Nr   2236 - Collision at 21,9
 * Move Nr   2248 - Collision at 1,26
 * Move Nr   2270 - Collision at 24,27
 * Move Nr   2286 - Collision at 21,19
 * Move Nr   2302 - Collision at 23,17
 * Move Nr   2322 - Collision at 9,12
 * Move Nr   2334 - Collision at 3,17
 * Move Nr   2356 - Collision at 34,27
 * Move Nr   2382 - Collision at 40,8
 * Move Nr   2400 - Collision at 18,25
 * Move Nr   2420 - Collision at 28,5
 * Move Nr   2438 - Collision at 10,27
 * Move Nr   2462 - Collision at 18,9
 * Move Nr   2472 - Collision at 45,20
 * Move Nr   2498 - Collision at 44,13
 * Move Nr   2526 - Collision at 46,20
 * Move Nr   2540 - Collision at 22,11
 * Move Nr   2562 - Collision at 13,9
 * Move Nr   2582 - Collision at 22,9
 * Move Nr   2592 - Collision at 30,17
 * Move Nr   2602 - Collision at 8,13
 * Move Nr   2622 - Collision at 18,10
 * Move Nr   2638 - Collision at 28,16
 * Move Nr   2662 - Collision at 46,2
 * Move Nr   2690 - Collision at 45,8
 * Move Nr   2700 - Collision at 3,13
 * Move Nr   2720 - Collision at 3,15
 * Move Nr   2746 - Collision at 46,3
 * Move Nr   2758 - Collision at 44,17
 * Move Nr   2782 - Collision at 29,10
 * Move Nr   2806 - Collision at 38,0
 * Move Nr   2826 - Collision at 22,25
 * Move Nr   2850 - Collision at 28,7
 * Move Nr   2864 - Collision at 26,25
 * Move Nr   2886 - Collision at 14,8
 * Move Nr   2898 - Collision at 27,24
 * Move Nr   2916 - Collision at 31,9
 * Move Nr   2930 - Collision at 13,7
 * Move Nr   2948 - Collision at 9,13
 * Move Nr   2958 - Collision at 39,10
 * Move Nr   2982 - Collision at 32,11
 * Move Nr   2998 - Collision at 45,17
 * Move Nr   3026 - Collision at 32,28
 * Move Nr   3040 - Collision at 27,27
 * Move Nr   3058 - Collision at 23,9
 * Move Nr   3068 - Collision at 8,18
 * Move Nr   3082 - Collision at 3,24
 * Move Nr   3106 - Collision at 39,25
 * Move Nr   3126 - Collision at 29,2
 * Move Nr   3138 - Collision at 45,1
 * Move Nr   3160 - Collision at 46,19
 * Move Nr   3188 - Collision at 44,14
 * Move Nr   3210 - Collision at 22,10
 * Move Nr   3220 - Collision at 39,8
 * Move Nr   3240 - Collision at 23,16
 * Move Nr   3268 - Collision at 20,10
 * Move Nr   3284 - Collision at 7,18
 * Move Nr   3306 - Collision at 30,3
 * Move Nr   3328 - Collision at 28,19
 * Move Nr   3340 - Collision at 12,9
 * Move Nr   3360 - Collision at 18,28
 * Move Nr   3384 - Collision at 43,13
 * Move Nr   3404 - Collision at 43,3
 * Move Nr   3424 - Collision at 1,22
 * Move Nr   3452 - Collision at 31,6
 * Move Nr   3474 - Collision at 14,27
 * Move Nr   3502 - Collision at 39,27
 * Move Nr   3516 - Collision at 44,4
 * Move Nr   3526 - Collision at 45,10
 * Move Nr   3542 - Collision at 33,10
 * Move Nr   3566 - Collision at 31,14
 * Move Nr   3576 - Collision at 24,19
 * Move Nr   3588 - Collision at 10,16
 * Move Nr   3614 - Collision at 32,1
 * Move Nr   3636 - Collision at 45,16
 * Move Nr   3652 - Collision at 10,21
 * Move Nr   3676 - Collision at 2,26
 * Move Nr   3688 - Collision at 4,27
 * Move Nr   3700 - Collision at 42,8
 * Move Nr   3718 - Collision at 28,21
 * Move Nr   3734 - Collision at 45,14
 * Move Nr   3746 - Collision at 8,20
 * Move Nr   3762 - Collision at 36,2
 * Move Nr   3782 - Collision at 1,12
 * Move Nr   3798 - Collision at 31,1
 * Move Nr   3818 - Collision at 44,9
 * Move Nr   3846 - Collision at 22,12
 * Move Nr   3870 - Collision at 37,9
 * Move Nr   3890 - Collision at 22,19
 * Move Nr   3914 - Collision at 46,8
 * Move Nr   3934 - Collision at 43,12
 * Move Nr   3952 - Collision at 13,10
 * Move Nr   3970 - Collision at 16,27
 * Move Nr   3996 - Collision at 22,8
 * Move Nr   4008 - Collision at 12,10
 * Move Nr   4028 - Collision at 8,21
 * Move Nr   4050 - Collision at 10,18
 * Move Nr   4064 - Collision at 28,12
 * Move Nr   4074 - Collision at 0,20
 * Move Nr   4100 - Collision at 21,8
 * Move Nr   4118 - Collision at 1,19
 * Move Nr   4138 - Collision at 8,17
 * Move Nr   4166 - Collision at 8,9
 * Move Nr   4178 - Collision at 43,21
 * Move Nr   4206 - Collision at 0,12
 * Move Nr   4232 - Collision at 2,19
 * Move Nr   4246 - Collision at 46,12
 * Move Nr   4272 - Collision at 39,2
 * Move Nr   4286 - Collision at 43,19
 * Move Nr   4304 - Collision at 1,21
 * Move Nr   4324 - Collision at 34,9
 * Move Nr   4338 - Collision at 12,27
 * Move Nr   4364 - Collision at 14,7
 * Move Nr   4374 - Collision at 22,22
 * Move Nr   4394 - Collision at 2,16
 * Move Nr   4410 - Collision at 16,10
 * Move Nr   4432 - Collision at 28,18
 * Move Nr   4444 - Collision at 44,0
 * Move Nr   4460 - Collision at 45,28
 * Move Nr   4478 - Collision at 39,0
 * Move Nr   4502 - Collision at 15,8
 * Move Nr   4514 - Collision at 24,15
 * Move Nr   4524 - Collision at 43,9
 * Move Nr   4536 - Collision at 46,10
 * Move Nr   4562 - Collision at 43,24
 * Move Nr   4586 - Collision at 12,7
 * Move Nr   4608 - Collision at 35,9
 * Move Nr   4626 - Collision at 44,22
 * Move Nr   4638 - Collision at 3,7
 * Move Nr   4658 - Collision at 28,15
 * Move Nr   4682 - Collision at 28,22
 * Move Nr   4702 - Collision at 31,4
 * Move Nr   4726 - Collision at 29,19
 * Move Nr   4746 - Collision at 9,10
 * Move Nr   4756 - Collision at 31,18
 * Move Nr   4766 - Collision at 33,28
 * Move Nr   4794 - Collision at 3,26
 * Move Nr   4822 - Collision at 44,11
 * Move Nr   4840 - Collision at 2,20
 * Move Nr   4864 - Collision at 40,10
 * Move Nr   4882 - Collision at 45,3
 * Move Nr   4894 - Collision at 13,8
 * Move Nr   4906 - Collision at 22,27
 * Move Nr   4930 - Collision at 29,21
 * Move Nr   4940 - Collision at 33,2
 * Move Nr   4952 - Collision at 23,12
 * Move Nr   4974 - Collision at 20,24
 * Move Nr   4986 - Collision at 0,14
 * Move Nr   5012 - Collision at 44,26
 * Move Nr   5040 - Collision at 30,6
 * Move Nr   5056 - Collision at 38,9
 * Move Nr   5074 - Collision at 31,28
 * Move Nr   5086 - Collision at 24,14
 * Move Nr   5114 - Collision at 30,8
 * Move Nr   5126 - Collision at 11,8
 * Move Nr   5152 - Collision at 44,20
 * Move Nr   5176 - Collision at 43,4
 * Move Nr   5196 - Collision at 23,21
 * Move Nr   5216 - Collision at 27,26
 * Move Nr   5232 - Collision at 23,10
 * Move Nr   5242 - Collision at 30,20
 * Move Nr   5252 - Collision at 9,19
 * Move Nr   5272 - Collision at 44,21
 * Move Nr   5294 - Collision at 41,9
 * Move Nr   5322 - Collision at 7,11
 * Move Nr   5340 - Collision at 30,13
 * Move Nr   5360 - Collision at 2,8
 * Move Nr   5370 - Collision at 28,13
 * Move Nr   5398 - Collision at 42,10
 * Move Nr   5426 - Collision at 43,18
 * Move Nr   5438 - Collision at 43,10
 * Move Nr   5466 - Collision at 33,9
 * Move Nr   5484 - Collision at 31,5
 * Move Nr   5494 - Collision at 8,14
 * Move Nr   5514 - Collision at 15,26
 * Move Nr   5534 - Collision at 42,1
 * Move Nr   5548 - Collision at 31,8
 * Move Nr   5560 - Collision at 38,10
 * Move Nr   5584 - Collision at 3,9
 * Move Nr   5596 - Collision at 37,2
 * Move Nr   5622 - Collision at 22,17
 * Move Nr   5648 - Collision at 3,12
 * Move Nr   5664 - Collision at 3,28
 * Move Nr   5688 - Collision at 28,17
 * Move Nr   5706 - Collision at 9,16
 * Move Nr   5716 - Collision at 25,27
 * Move Nr   5744 - Collision at 29,18
 * Move Nr   5764 - Collision at 16,8
 * Move Nr   5776 - Collision at 11,10
 * Move Nr   5802 - Collision at 21,11
 * Move Nr   5812 - Collision at 44,12
 * Move Nr   5826 - Collision at 45,21
 * Move Nr   5836 - Collision at 0,26
 * Move Nr   5854 - Collision at 1,9
 * Move Nr   5876 - Collision at 36,8
 * Move Nr   5898 - Collision at 23,18
 * Move Nr   5926 - Collision at 42,3
 * Move Nr   5950 - Collision at 19,7
 * Move Nr   5962 - Collision at 38,3
 * Move Nr   5974 - Collision at 32,2
 * Move Nr   5994 - Collision at 30,11
 * Move Nr   6022 - Collision at 19,9
 * Move Nr   6044 - Collision at 29,22
 * Move Nr   6060 - Collision at 31,3
 * Move Nr   6084 - Collision at 29,9
 * Move Nr   6108 - Collision at 31,24
 * Move Nr   6128 - Collision at 16,9
 * Move Nr   6140 - Collision at 24,18
 * Move Nr   6166 - Collision at 10,24
 * Move Nr   6180 - Collision at 23,19
 * Move Nr   6196 - Collision at 3,11
 * Move Nr   6216 - Collision at 31,20
 * Move Nr   6228 - Collision at 13,26
 * Move Nr   6244 - Collision at 9,18
 * Move Nr   6268 - Collision at 31,16
 * Move Nr   6290 - Collision at 19,26
 * Move Nr   6312 - Collision at 31,11
 * Move Nr   6336 - Collision at 32,26
 * Move Nr   6358 - Collision at 24,21
 * Move Nr   6382 - Collision at 10,15
 * Move Nr   6408 - Collision at 15,24
 * Move Nr   6436 - Collision at 33,4
 * Move Nr   6462 - Collision at 38,1
 * Move Nr   6488 - Collision at 23,15
 * Move Nr   6510 - Collision at 46,16
 * Move Nr   6526 - Collision at 21,13
 * Move Nr   6544 - Collision at 43,0
 * Move Nr   6564 - Collision at 10,9
 * Move Nr   6584 - Collision at 45,15
 * Move Nr   6610 - Collision at 28,8
 * Move Nr   6630 - Collision at 22,15
 * Move Nr   6640 - Collision at 9,9
 * Move Nr   6658 - Collision at 31,15
 * Move Nr   6678 - Collision at 36,1
 * Move Nr   6704 - Collision at 39,1
 * Move Nr   6728 - Collision at 23,20
 * Move Nr   6748 - Collision at 45,19
 * Move Nr   6770 - Collision at 29,7
 * Move Nr   6784 - Collision at 0,21
 * Move Nr   6806 - Collision at 29,6
 * Move Nr   6822 - Collision at 17,7
 * Move Nr   6838 - Collision at 30,18
 * Move Nr   6854 - Collision at 22,21
 * Move Nr   6872 - Collision at 34,8
 * Move Nr   6900 - Collision at 30,24
 * Move Nr   6916 - Collision at 6,28
 * Move Nr   6932 - Collision at 21,14
 * Move Nr   6960 - Collision at 37,0
 * Move Nr   6988 - Collision at 38,27
 * Move Nr   7006 - Collision at 22,14
 * Move Nr   7016 - Collision at 44,2
 * Move Nr   7042 - Collision at 7,17
 * Move Nr   7052 - Collision at 10,10
 * Move Nr   7070 - Collision at 15,28
 * Move Nr   7082 - Collision at 17,9
 * Move Nr   7102 - Collision at 20,8
 * Move Nr   7130 - Collision at 32,10
 * Move Nr   7142 - Collision at 10,11
 * Move Nr   7160 - Collision at 35,3
 * Move Nr   7186 - Collision at 0,16
 * Move Nr   7214 - Collision at 43,28
 * Move Nr   7232 - Collision at 29,20
 * Move Nr   7252 - Collision at 10,12
 * Move Nr   7272 - Collision at 42,9
 * Move Nr   7298 - Collision at 30,16
 * Move Nr   7322 - Collision at 28,11
 * Move Nr   7350 - Collision at 30,10
 * Move Nr   7374 - Collision at 22,20
 * Move Nr   7386 - Collision at 1,8
 * Move Nr   7412 - Collision at 8,11
 * Move Nr   7428 - Collision at 11,9
 * Move Nr   7440 - Collision at 37,27
 * Move Nr   7458 - Collision at 30,4
 * Move Nr   7478 - Collision at 7,21
 * Move Nr   7496 - Collision at 31,12
 * Move Nr   7522 - Collision at 36,0
 * Move Nr   7542 - Collision at 9,26
 * Move Nr   7554 - Collision at 18,7
 * Move Nr   7576 - Collision at 37,8
 * Move Nr   7590 - Collision at 9,20
 * Move Nr   7602 - Collision at 38,25
 * Move Nr   7626 - Collision at 39,28
 * Move Nr   7640 - Collision at 29,16
 * Move Nr   7668 - Collision at 3,20
 * Move Nr   7680 - Collision at 29,8
 * Move Nr   7700 - Collision at 44,15
 * Move Nr   7718 - Collision at 10,19
 * Move Nr   7730 - Collision at 28,6
 * Move Nr   7746 - Collision at 22,18
 * Move Nr   7758 - Collision at 44,8
 * Move Nr   7780 - Collision at 43,14
 * Move Nr   7792 - Collision at 46,21
 * Move Nr   7820 - Collision at 45,2
 * Move Nr   7832 - Collision at 1,16
 * Move Nr   7850 - Collision at 17,8
 * Move Nr   7866 - Collision at 42,2
 * Move Nr   7876 - Collision at 15,9
 * Move Nr   7902 - Collision at 34,24
 * Move Nr   7930 - Collision at 12,8
 * Move Nr   7940 - Collision at 43,8
 * Move Nr   7962 - Collision at 2,10
 * Move Nr   7978 - Collision at 10,14
 * Move Nr   8000 - Collision at 29,4
 * Move Nr   8016 - Collision at 7,24
 * Move Nr   8032 - Collision at 21,16
 * Move Nr   8054 - Collision at 24,13
 * Move Nr   8066 - Collision at 2,24
 * Move Nr   8086 - Collision at 2,18
 * Move Nr   8112 - Collision at 1,18
 * Move Nr   8122 - Collision at 34,1
 * Move Nr   8142 - Collision at 24,16
 * Move Nr   8152 - Collision at 9,21
 * Move Nr   8172 - Collision at 9,8
 * Move Nr   8198 - Collision at 45,24
 * Move Nr   8222 - Collision at 20,9
 * Move Nr   8242 - Collision at 29,17
 * Move Nr   8252 - Collision at 24,20
 * Move Nr   8280 - Collision at 43,17
 * Move Nr   8306 - Collision at 40,27
 * Move Nr   8324 - Collision at 0,8
 * Move Nr   8342 - Collision at 36,9
 * Move Nr   8354 - Collision at 0,19
 * Move Nr   8374 - Collision at 8,24
 * Move Nr   8388 - Collision at 8,22
 * Move Nr   8410 - Collision at 0,25
 * Move Nr   8420 - Collision at 32,9
 * Move Nr   8444 - Collision at 9,17
 * Move Nr   8456 - Collision at 37,1
 * Move Nr   8466 - Collision at 14,10
 * Move Nr   8492 - Collision at 46,18
 * Move Nr   8514 - Collision at 35,10
 * Move Nr   8540 - Collision at 29,12
 * Move Nr   8558 - Collision at 28,9
 * Move Nr   8576 - Collision at 30,9
 * Move Nr   8594 - Collision at 7,15
 * Move Nr   8606 - Collision at 31,7
 * Move Nr   8630 - Collision at 24,12
 * Move Nr   8646 - Collision at 8,26
 * Move Nr   8660 - Collision at 21,26
 * Move Nr   8688 - Collision at 27,25
 * Move Nr   8710 - Collision at 8,19
 * Move Nr   8738 - Collision at 20,11
 * Move Nr   8756 - Collision at 8,15
 * Move Nr   8772 - Collision at 21,28
 * Move Nr   8798 - Collision at 32,24
 * Move Nr   8808 - Collision at 10,13
 * Move Nr   8818 - Collision at 22,16
 * Move Nr   8836 - Collision at 19,28
 * Move Nr   8848 - Collision at 46,14
 * Move Nr   8860 - Collision at 24,11
 * Move Nr   8884 - Collision at 34,2
 * Move Nr   8896 - Collision at 9,11
 * Move Nr   8920 - Collision at 1,14
 * Move Nr   8944 - Collision at 30,5
 * Move Nr   8964 - Collision at 9,25
 * Move Nr   8980 - Collision at 19,8
 * Move Nr   8998 - Collision at 1,13
 * Move Nr   9014 - Collision at 0,28
 * Move Nr   9024 - Collision at 30,2
 * Move Nr   9044 - Collision at 17,10
 * Move Nr   9062 - Collision at 8,12
 * Move Nr   9074 - Collision at 24,10
 * Move Nr   9092 - Collision at 10,17
 * Move Nr   9104 - Collision at 36,3
 * Move Nr   9128 - Collision at 36,10
 * Move Nr   9144 - Collision at 0,17
 * Move Nr   9168 - Collision at 39,24
 * Move Nr   9188 - Collision at 2,12
 * Move Nr   9202 - Collision at 25,26
 * Move Nr   9222 - Collision at 46,13
 * Move Nr   9236 - Collision at 44,18
 * Move Nr   9250 - Collision at 37,10
 * Move Nr   9274 - Collision at 41,8
 * Move Nr   9286 - Collision at 1,11
 * Move Nr   9300 - Collision at 3,14
 * Move Nr   9320 - Collision at 44,1
 * Move Nr   9338 - Collision at 40,9
 * Move Nr   9356 - Collision at 15,10
 * Move Nr   9372 - Collision at 2,7
 * Move Nr   9394 - Collision at 1,20
 * Move Nr   9404 - Collision at 31,21
 * Move Nr   9432 - Collision at 46,1
 * Move Nr   9444 - Collision at 7,16
 * Move Nr   9472 - Collision at 30,21
 * Move Nr   9494 - Collision at 36,27
 * Move Nr   9514 - Collision at 42,26
 * Move Nr   9526 - Collision at 16,7
 * Move Nr   9550 - Collision at 37,26
 * Move Nr   9572 - Collision at 26,27
 * Move Nr   9590 - Collision at 34,3
 * Move Nr   9618 - Collision at 30,7
 * Move Nr   9644 - Collision at 30,19
 * Move Nr   9660 - Collision at 11,11
 * Move Nr   9676 - Collision at 8,16
 * Move Nr   9700 - Collision at 46,27
 * Move Nr   9722 - Collision at 9,14
 * Move Nr   9734 - Collision at 9,24
 * Move Nr   9748 - Collision at 6,24
 * Move Nr   9762 - Collision at 29,14
 * Move Nr   9772 - Collision at 32,3
 * Move Nr   9782 - Collision at 23,11
 * Move Nr   9796 - Collision at 35,0
 * Move Nr   9816 - Collision at 31,26
 * Move Nr   9830 - Collision at 10,20
 * Move Nr   9850 - Collision at 44,10
 * Move Nr   9874 - Collision at 46,25
 * Move Nr   9884 - Collision at 0,11
 * Move Nr   9910 - Collision at 43,11
 * Move Nr   9936 - Collision at 2,21
 * Move Nr   9960 - Collision at 21,21
 * Move Nr   9988 - Collision at 21,24
 * Move Nr  10016 - Collision at 35,8
 * Move Nr  10042 - Collision at 28,27
 * Move Nr  10060 - Collision at 46,9
 * Move Nr  10082 - Collision at 30,25
 * Move Nr  10100 - Collision at 1,28
 * Move Nr  10124 - Collision at 0,24
 * Move Nr  10150 - Collision at 45,0
 * Move Nr  10176 - Collision at 15,27
 * Move Nr  10192 - Collision at 10,8
 * Move Nr  10208 - Collision at 21,17
 * Move Nr  10224 - Collision at 30,28
 * Move Nr  10242 - Collision at 3,16
 * Move Nr  10262 - Collision at 1,10
 * Move Nr  10274 - Collision at 33,1
 * Move Nr  10286 - Collision at 44,28
 * Move Nr  10312 - Collision at 0,22
 * Move Nr  10338 - Collision at 13,27
 * Move Nr  10348 - Collision at 21,22
 * 
 */
