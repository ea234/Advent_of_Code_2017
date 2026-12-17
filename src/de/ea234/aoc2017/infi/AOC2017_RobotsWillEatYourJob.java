package de.ea234.aoc2017.infi;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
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
 * https://github.com/ea234/Advent_of_Code_2017/blob/main/src/de/ea234/aoc2017/infi/AOC2017_RobotsWillEatYourJob.java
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
 * The collision points are the location for building the message map. 
 *
 * -------------------------------------------------------------------------------------
 * 
 * Move Nr      1 - Instruction 1,0        - Robot 1  1,0          - Robot 2  1,0        
 * Move Nr      2 - Instruction 0,-1       - Robot 1  1,0          - Robot 2  1,0        
 * Move Nr      2 - #### Collision at 1,0      ####
 * Move Nr      3 - Instruction 0,1        - Robot 1  1,1          - Robot 2  1,1        
 * Move Nr      4 - Instruction -1,0       - Robot 1  1,1          - Robot 2  1,1        
 * Move Nr      5 - Instruction -1,0       - Robot 1  0,1          - Robot 2  0,1        
 * Move Nr      6 - Instruction 0,1        - Robot 1  0,1          - Robot 2  0,1        
 * Move Nr      6 - #### Collision at 0,1      ####
 * Move Nr      7 - Instruction 0,-1       - Robot 1  0,0          - Robot 2  0,0        
 * Move Nr      8 - Instruction 1,0        - Robot 1  0,0          - Robot 2  0,0        
 * 
 * Grid Height 1
 * Grid Width  1
 * 
 * Result Part 1: 2
 *
 * -------------------------------------------------------------------------------------
 * 
 * Move Nr     26 - Collision-Nr   1 - #### Collision at 24,38     Robot  2 with Robot  1 ####
 * Move Nr     38 - Collision-Nr   2 - #### Collision at 18,23     Robot  2 with Robot  1 ####
 * Move Nr     52 - Collision-Nr   3 - #### Collision at 20,8      Robot  2 with Robot  1 ####
 * Move Nr     62 - Collision-Nr   4 - #### Collision at 16,7      Robot  2 with Robot  1 ####
 * ...
 * Move Nr  10286 - Collision-Nr 537 - #### Collision at 28,44     Robot  2 with Robot  1 ####
 * Move Nr  10312 - Collision-Nr 538 - #### Collision at 22,0      Robot  2 with Robot  1 ####
 * Move Nr  10338 - Collision-Nr 539 - #### Collision at 27,13     Robot  2 with Robot  1 ####
 * Move Nr  10348 - Collision-Nr 540 - #### Collision at 22,21     Robot  2 with Robot  1 ####
 * 
 * 
 * Robot  1 - Collisions Caused   0
 * Robot  2 - Collisions Caused 540
 * 
 * Grid Height 28
 * Grid Width  46
 * 
 * Result Part 1: 540
 * 
 * 
 * .................................................          .................................................
 * ....................................#####...###..          ....................................#####...###..
 * ...............................##########..#####.          ...............................##########..#####.
 * ..............................###########..#####.          ..............................###########..#####.
 * ..............................##########...#####.          ..............................##########...#####.
 * ..............................#####.........###..          ..............................#####.........###..
 * .............................#####...............          .............................#####...............
 * .............................####................          .............................####................
 * ...##........########........####................          ...##........########........####................
 * .####.....##############.....###################.          .####.....##############.....###################.
 * .####....################....###################.          .####....################....###################.
 * .####...##################...###################.          .####...##################...###################.
 * .####...#####........#####...#####.........#####.          .####...#####........#####...#####.........#####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .####...####..........####...####...........####.          .####...####..........####...####...........####.
 * .##.....##............##.....##.............##...          .##.....##............##.....##.............##...
 * .................................................          .................................................
 * .#####.#####....#...####....#..#####....#...###..          ..####..####.#####..####..###...###...###...####.
 * .#........#....##..#...#...##..#.......##..#...#.          .#.....#...#....#..#.....#...#.#...#.#...#.#.....
 * .####....##...#.#...####..#.#..####...#.#..#.#.#.          .####...####...##..####.....#..#.#.#....#..####..
 * .....#.....#.#####.....#.#####.....#.#####.#...#.          .#...#.....#.....#.#...#...#...#...#...#...#...#.
 * .####..####.....#..####.....#..####.....#...###..          ..###..####..####...###..#####..###..#####..###..
 * .................................................          .................................................
 * 
 * *************************************************************************************
 * 
 * Robot  1 - Collisions Caused    4
 * Robot  2 - Collisions Caused  525
 * Robot  3 - Collisions Caused 1046
 * 
 * Grid Height 28
 * Grid Width  46
 * 
 * Result Part 1: 1575
 * 
 * .................................................
 * ....................................#####...###..
 * ...............................##########..#####.
 * ..............................###########..#####.
 * ..............................##########...#####.
 * ..............................#####.........###..
 * .............................#####...............
 * .............................####................
 * ...##........########........####................
 * .####.....##############.....###################.
 * .####....################....###################.
 * .####...##################...###################.
 * .####...#####........#####...#####.........#####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .####...####..........####...####...........####.
 * .##.....##............##.....##.............##...
 * .................................................
 * ...#....###....#....###..#####..###..#####..####.
 * ..##...#...#..##...#...#.....#.#...#....#..#...#.
 * ...#...#.#.#...#......#.....#..#.#.#...##...####.
 * ...#...#...#...#.....#.....#...#...#.....#.....#.
 * ...#....###....#...#####...#....###..####..####..
 * .................................................
 * 
 * </pre>
 */
public class AOC2017_RobotsWillEatYourJob
{
  private static Properties map_grid    = null;

  private static int        grid_height =   -1;

  private static int        grid_width  =   -1;

  public static void main( String[] args )
  {
    calculate01( "[0,0][1,1](1,0)(0,-1)(0,1)(-1,0)(-1,0)(0,1)(0,-1)(1,0)", true );

    calculate01( getListProd( "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__infi_challenge_input_1.txt" ), false );

    /*
     * 2 Robots
     */
    String collision_map_1 = calculate01( getListProd( "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__infi_challenge_input.txt"   ), false );

    String collision_map_2 = calculate01( getListProd( "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__infi_challenge_input_1.txt" ), false );

    wl( combineStrings( collision_map_1, collision_map_2 ) );

    /*
     * 3 Robots
     */
    String collision_map_3 = calculate01( getListProd( "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__infi_challenge_input_2.txt" ), false );

    wl( collision_map_3 );

    System.exit( 0 );
  }

  private static String calculate01( String pString, boolean pKnzDebug )
  {
    wl( "" );
    wl( "--------------------------------------------------------------------------------" );

    /*
     * Reset the global grid variables
     */
    grid_height = -1;
    grid_width  = -1;

    map_grid = new Properties();

    /*
     * *******************************************************************************************************
     * Get all robots from input to a list 
     * *******************************************************************************************************
     */

    /*
     * Search the first opening bracket for the move instructions
     */
    int robot_init_index_end = pString.indexOf( "(" );

    /*
     * Create an array with the robots.
     * Initialize them with the according init parameters.
     */

    ArrayList< Robot > robot_list = new ArrayList<>();

    String robot_init_locations = "]" + pString.substring( 0, robot_init_index_end ) + "[";

    List< String > robot_init_list = Arrays.stream( robot_init_locations.split( "\\]\\[" ) ).map( String::trim ).collect( Collectors.toList() );

    int robot_count = 0;

    for ( String cur_init : robot_init_list )
    {
      if ( !cur_init.isBlank() )
      {
        robot_count++;

        robot_list.add( new Robot( robot_count, cur_init ) );
      }
    }

    /*
     * *******************************************************************************************************
     * Create a list for the move instructions and do the moves 
     * *******************************************************************************************************
     */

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
    int robot_to_move_index = 0;

    /*
     * Index in the move instructions
     */
    int cur_index = 1;

    boolean knz_debug_collisions = false;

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
         * Get the current robot to move instance from the list
         */
        Robot robot_to_move_inst = robot_list.get( robot_to_move_index );

        /*
         * Feed the move instruction to the current move robot
         */
        robot_to_move_inst.doMove( move_instruction_list.get( cur_index ) );

        /*
         * Do some debug info
         */
        if ( pKnzDebug )
        {
          wl( String.format( "Move Nr %6d - Instruction %-10s - Robot 1  %-11s", cur_index, move_instruction_list.get( cur_index ), robot_to_move_inst.getPosition() ) );
        }

        for ( Robot cur_robot : robot_list )
        {
          /*
           * Check for a collision between the robots
           */
          if ( robot_to_move_inst.checkCollision( cur_robot ) )
          {
            /*
             * If there was a collision, increase the collision counter.
             */
            result_part_1++;

            if ( knz_debug_collisions )
            {
              wl( String.format( "Move Nr %6d - Collision-Nr %3d - #### Collision at %-8s  Robot %2d with Robot %2d ####", cur_index, result_part_1, robot_to_move_inst.getPosition(), robot_to_move_inst.getRobotNr(), cur_robot.getRobotNr() ) );
            }

            /*
             * Mark the collision location in the map
             */
            setMapChar( robot_to_move_inst.getRow(), robot_to_move_inst.getCol(), '#' );
          }
        }

        /*
         * Increase the robot to move index
         */
        robot_to_move_index++;

        /*
         * Loop back to front, if all robots have moved
         */
        if ( robot_to_move_index == robot_count ) robot_to_move_index = 0;
      }

      /*
       * Increase the index for the next move instruction
       */
      cur_index++;
    }

    wl( "" );
    wl( "" );

    for ( Robot cur_robot : robot_list )
    {
      wl( String.format( "Robot %2d - Collisions Caused %4d", cur_robot.getRobotNr(), cur_robot.getCollisionCaused() ) );
    }

    wl( "" );
    wl( "Grid Height     " + grid_height );
    wl( "Grid Width      " + grid_width );
    wl( "" );
    wl( "Result Part 1: " + result_part_1 );
    wl( "" );

    /*
     * Return the debug map with a border of 1 line and 1 col 
     */
    return getMapDebug( -1, -1, grid_height + 1, grid_width + 1 );
  }

  private static class Robot
  {
    private int robot_nr         = 0;

    private int cur_y            = 0;

    private int cur_x            = 0;

    private int collision_caused = 0;

    public Robot( int pRobotNr, String pInstruction )
    {
      robot_nr = pRobotNr;

      int index_split = pInstruction.indexOf( ',' );

      cur_x = Integer.valueOf( pInstruction.substring( 0, index_split ).trim() );

      cur_y = Integer.valueOf( pInstruction.substring( index_split + 1 ).trim() );
    }

    private void doMove( String pInstruction )
    {
      int index_split = pInstruction.indexOf( ',' );

      int delta_x = Integer.valueOf( pInstruction.substring( 0, index_split ).trim() );

      int delta_y = Integer.valueOf( pInstruction.substring( index_split + 1 ).trim() );

      cur_x += delta_x;
      cur_y += delta_y;
    }

    public boolean checkCollision( Robot pRobot )
    {
      /*
       * Cant collide with itself
       * return false
       */
      if ( this.getRobotNr() == pRobot.getRobotNr() ) return false;

      /*
       * If a collision is detected, increase the collision caused counter
       */
      if ( ( this.getRow() == pRobot.getRow() ) && ( this.getCol() == pRobot.getCol() ) )
      {
        collision_caused++;

        return true;
      }

      return false;
    }

    private int getCollisionCaused()
    {
      return collision_caused;
    }

    private int getRobotNr()
    {
      return robot_nr;
    }

    private int getRow()
    {
      return cur_y;
    }

    private int getCol()
    {
      return cur_x;
    }

    private String getPosition()
    {
      return String.format( "%d,%d", cur_y, cur_x );
    }

    public String toString()
    {
      return String.format( "Robot Nr %1d - Row %5d - Col %5d ", robot_nr, cur_y, cur_x );
    }
  }

  private static void setMapChar( int pRow, int pCol, char pChar )
  {
    if ( pRow > grid_height ) grid_height = pRow;

    if ( pCol > grid_width  ) grid_width  = pCol;

    map_grid.setProperty( "R" + pRow + "C" + pCol, "" + pChar );
  }

  private static char getMapChar( int pRow, int pCol )
  {
    return map_grid.getProperty( "R" + pRow + "C" + pCol, "." ).charAt( 0 );
  }

  private static String getMapDebug( int pFromRow, int pFromCol, int pToRow, int pToCol )
  {
    StringBuilder debug_map = new StringBuilder();

    for ( int cur_row = pFromRow; cur_row <= pToRow; cur_row++ )
    {
      for ( int cur_col = pFromCol; cur_col <= pToCol; cur_col++ )
      {
        debug_map.append( getMapChar( cur_row, cur_col ) );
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

      string_builder.append( str_a ).append( "    " ).append( str_b );

      if ( line_index < max_lines - 1 )
      {
        string_builder.append( "\n" );
      }
    }

    return string_builder.toString();
  }

  private static String getListProd( String pFileName )
  {
    List< String > string_array = null;

    try
    {
      string_array = Files.readAllLines( Path.of( pFileName ) );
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
