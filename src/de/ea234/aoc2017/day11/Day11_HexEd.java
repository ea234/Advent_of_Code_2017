package de.ea234.aoc2017.day11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * </pre> 
 * --- Day 11: Hex Ed ---
 * https://adventofcode.com/2017/day/11
 * 
 * https://www.reddit.com/r/adventofcode/comments/7izym2/2017_day_11_solutions/
 * 
 *    
 * Similar Challenge:
 * --- AOC 2020 - Day 24: Lobby Layout ---
 * https://adventofcode.com/2020/day/24
 * 
 * https://github.com/ea234/Advent_of_Code_2020/blob/main/src/day_24__Lobby_Layout.ts
 * 
 * 
 * 
 * https://codegolf.stackexchange.com/questions/70166/draw-and-label-an-ascii-hexagonal-grid
 *          _____         _____         _____
 *         /     \       /     \       /     \
 *   _____/ -2,-1 \_____/  0,-1 \_____/  2,-1 \_____
 *  /     \       /     \       /     \       /     \
 * / -3,-1 \_____/ -1,-1 \_____/  1,-1 \_____/  3,-1 \
 * \       /     \       /     \       /     \       /
 *  \_____/ -2,0  \_____/  0,0  \_____/  2,0  \_____/
 *  /     \    se /     \       /     \       /     \
 * / -3,0  \_____/ -1,0  \_____/  1,0  \_____/  3,0  \
 * \       /     \   C   /     \       /     \       /
 *  \_____/ -2,1  \_____/  0,1  \_____/  2,1  \_____/
 *  /     \   B   /     \       /     \       /     \
 * / -3,1  \_____/ -1,1  \_____/  1,1  \_____/  3,1  \
 * \   A   /     \       /     \       /     \       /
 *  \_____/       \_____/       \_____/       \_____/
 *
 * -----------------------------------------------------------
 * All hexagons in row 1  
 *          _____         _____         _____
 *         /     \       /     \       /     \       
 *   _____/ -2,1  \_____/  0,1  \_____/  2,1  \_____
 *  /     \       /     \       /     \       /     \
 * / -3,1  \_____/ -1,1  \_____/  1,1  \_____/  3,1  \
 * \       /     \       /     \       /     \       /
 *  \_____/       \_____/       \_____/       \_____/
 *
 * -----------------------------------------------------------
 *   
 *   \ n  /
 * nw +--+ ne
 *   /    \
 * -+      +-
 *   \    /
 * sw +--+ se
 *   / s  \  
 *                 _____         _____         ____
 *                /     \       /     \       /     \
 *          _____/ -1,0  \_____/  1,0  \_____/  3,0  \
 *         /     \   C   /     \   F   /     \       /
 *   _____/ -2,1  \_____/  0,1  \_____/  2,1  \_____/
 *  /     \   B   /     \       /     \   E   /     \
 * / -3,1  \_____/ -1,1  \_____/  1,1  \_____/  3,1  \
 * \   A   /     \       /     \       /     \   D   /
 *  \_____/       \_____/       \_____/       \_____/
 *  
 *  
 * N = row -, col stays the same
 * S = row +, col stays the same
 *  
 *  
 * NE = Column odd  = col + 1, row stays the same  =  A -> B
 * NE = Column even = col + 1, row - 1             =  B -> C       
 *  
 * NW = Column odd  = col - 1, row stays the same  =  D -> E
 * NW = Column even = col - 1, row - 1             =  E -> F
 *  
 * 
 * SW = Column odd  = col - 1, row + 1              = C -> B
 * SW = Column even = col - 1, row stays the same   = B -> A 
 *  
 * SE = Column odd  = col + 1, row + 1              = F -> E
 * SE = Column even = col + 1, row stays the same   = E -> D
 *  
 * </pre> 
 * 
 */

public class Day11_HexEd
{
  private static final int COLUMN_IS_EVEN = 0;

  private static final int COLUMN_IS_ODD  = 1;

  public static void main( String[] args )
  {
    testHexagon( "ne,ne,ne",        3 );
    testHexagon( "ne,ne,sw,sw",     0 );
    testHexagon( "ne,ne,s,s",       2 );
    testHexagon( "se,sw,se,sw,sw",  3 );

    System.exit( 0 );
  }

  private static void testHexagon( String pString, int pExpectedSteps )
  {
    List< String > list_directions = Arrays.stream( pString.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    long step_counter = 0;

    long grid_row     = 0;
    long grid_col     = 0;

    for ( String input_str : list_directions )
    {
      step_counter++;

      /*
       * Calculate the parity.
       * If bit 1 is set, the column is odd
       * If bit 1 is clear, the number is even
       * 
       * https://www.geeksforgeeks.org/java/java-program-to-check-if-a-given-integer-is-odd-or-even/
       * 
       */
      int parity = (int) ( grid_col & 1 );

      switch ( input_str )
      {
        case "n" :

          grid_row -= 1;

          break;

        case "s" :

          grid_row += 1;

          break;

        case "ne" :

          // NE = Column odd  = col + 1, row stays the same  =  A -> B
          // NE = Column even = col + 1, row - 1             =  B -> C       

          grid_col += 1;

          if ( parity == COLUMN_IS_EVEN )
          {
            grid_row -= 1;
          }

          break;

        case "nw" :

          // NW = Column odd  = col - 1, row stays the same  =  D -> E
          // NW = Column even = col - 1, row - 1             =  E -> F

          grid_col -= 1;

          if ( parity == COLUMN_IS_EVEN )
          {
            grid_row -= 1;
          }

          break;

        case "se" :

          // SE = Column odd  = col + 1, row + 1              = F -> E
          // SE = Column even = col + 1, row stays the same   = E -> D

          grid_col += 1;

          if ( parity == COLUMN_IS_ODD )
          {
            grid_row += 1;
          }

          break;

        case "sw" :

          // SW = Column odd  = col - 1, row + 1              = C -> B
          // SW = Column even = col - 1, row stays the same   = B -> A 

          grid_col -= 1;

          if ( parity == COLUMN_IS_ODD )
          {
            grid_row += 1;
          }

          break;

        default :

          wl( "Unknown direction: " + input_str );
          break;
      }

      wl( String.format( "Nr %5d   %-3s   parity %1d %-4s   R %5d   C %5d", step_counter, input_str, parity, ( parity == COLUMN_IS_EVEN ? "even" : "odd" ), grid_row, grid_col ) );
    }
  }

  private static String getListProd()
  {
    String string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__day11_input.txt";

    try
    {
      string_array = Files.readString( Path.of( datei_input ) );
    }
    catch ( IOException e )
    {
      e.printStackTrace();
    }

    return string_array;
  }

  private static void wl( String pString ) // wl = short for "write log"
  {
    System.out.println( pString );
  }
}
