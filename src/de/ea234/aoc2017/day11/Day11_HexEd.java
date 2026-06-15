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
 *  /     \       /     \       /     \   I   /     \
 * / -3,-1 \_____/ -1,-1 \_____/  1,-1 \_____/  3,-1 \
 * \       /     \       /     \       /     \       /
 *  \_____/ -2,0  \_____/  0,0  \_____/  2,0  \_____/
 *  /     \    se /     \       /     \   H   /     \
 * / -3,0  \_____/ -1,0  \_____/  1,0  \_____/  3,0  \
 * \       /     \   C   /     \   F   /     \       /
 *  \_____/ -2,1  \_____/  0,1  \_____/  2,1  \_____/
 *  /     \   B   /     \       /     \   E   /     \
 * / -3,1  \_____/ -1,1  \_____/  1,1  \_____/  3,1  \
 * \   A   /     \       /     \       /     \   D   /
 *  \_____/       \_____/       \_____/       \_____/
 *
 * -----------------------------------------------------------
 * All hexagons in row 1  
 *          _____         _____         _____
 *         /     \       /     \       /     \       
 *   _____/ -2,1  \_____/  0,1  \_____/  2,1  \_____
 *  /     \   B   /     \       /     \   E   /     \
 * / -3,1  \_____/ -1,1  \_____/  1,1  \_____/  3,1  \
 * \   A   /     \       /     \       /     \   D   /
 *  \_____/       \_____/       \_____/       \_____/
 *
 * -----------------------------------------------------------
 *   
 *   \  n  /
 * nw +---+ ne                          _____
 *   /     \                           /     \
 * -+       +-                   _____/  2,-1 \
 *   \     /                    /     \   I   /
 * sw +---+ se            _____/  1,-1 \_____/
 *   /  s  \             /     \       /     \
 *                 _____/  0,0  \_____/  2,0  \_____
 *                /     \       /     \   H   /     \
 *          _____/ -1,0  \_____/  1,0  \_____/  3,0  \
 *         /     \   C   /     \   F   /     \   G   /
 *   _____/ -2,1  \_____/  0,1  \_____/  2,1  \_____/
 *  /     \   B   /     \       /     \   E   /     \
 * / -3,1  \_____/ -1,1  \_____/  1,1  \_____/  3,1  \
 * \   A   /     \       /     \       /     \   D   /
 *  \_____/       \_____/       \_____/       \_____/
 *  
 * A -> I  = R1C-3  ->  R-1C2
 * 
 * Shortest path
 * R  1    C -3     
 * R  1    C -2
 * R  0    C -1
 * R  0    C  0
 * R -1    C  1
 * R -1    C  1
 * 
 * 
 * ne,ne,se,ne,n,ne
 * 
 * Diffrence Row = ABS( 1 - (-1) ) 
 * Diffrence Row = ABS( 1 - (-1) ) 
 *           
 *
 * --------- Path 1 --------------------------------------------
 * Directions = ne,ne,se,ne,n,ne
 * 
 * Nr     0         parity 1 odd    R   1  C  -3
 * 
 * Nr     1   ne    Parity 1 odd    R   1  C  -3 -->  R   1  C  -2
 * Nr     2   ne    Parity 0 even   R   1  C  -2 -->  R   0  C  -1
 * Nr     3   se    Parity 1 odd    R   0  C  -1 -->  R   1  C   0
 * Nr     4   ne    Parity 0 even   R   1  C   0 -->  R   0  C   1
 * Nr     5   n     Parity 1 odd    R   0  C   1 -->  R  -1  C   1
 * Nr     6   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * 
 * --------- Path 2 Direct -------------------------------------
 * 
 * Directions = ne,ne,ne,ne,ne
 * 
 * Nr     0         parity 1 odd    R   1  C  -3
 * 
 * Nr     1   ne    Parity 1 odd    R   1  C  -3 -->  R   1  C  -2
 * Nr     2   ne    Parity 0 even   R   1  C  -2 -->  R   0  C  -1
 * Nr     3   ne    Parity 1 odd    R   0  C  -1 -->  R   0  C   0
 * Nr     4   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     5   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * 
 * 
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
 * 
 * Distance:
 * A -> D = R1C-3 -> R1C3  = 6
 * A -> I = R1C-3 -> R-1C2 = 6
 * 
 * 
 * Columns the same, distance difference between the rows
 * 
 * if ( col_a == col_b )  distance = ABS( row_a - row_b )
 * 
 * 
 * Rows the same, distance difference between the columns
 * 
 * if ( row_a == row_b )  distance = ABS( col_a - col_b )
 * 
 * 
 *  
 * 
 * ------------------------------------------------------------------------------
 * Directions = ne,ne,ne
 * 
 * Nr     0         parity 0 even   R   0   C   0
 * 
 * Nr     1   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     2   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * Nr     3   ne    Parity 0 even   R  -1  C   2 -->  R  -2  C   3
 * 
 * 
 * row = 2
 * col = 3
 *       5
 * 
 * ------------------------------------------------------------------------------
 * Directions = ne,ne,sw,sw
 * 
 * Nr     0         parity 0 even   R   0   C   0
 * 
 * Nr     1   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     2   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * Nr     3   sw    Parity 0 even   R  -1  C   2 -->  R  -1  C   1
 * Nr     4   sw    Parity 1 odd    R  -1  C   1 -->  R   0  C   0
 * 
 * 
 * row = 0
 * col = 0
 *       0
 * 
 * ------------------------------------------------------------------------------
 * Directions = ne,ne,s,s
 * 
 * Nr     0         parity 0 even   R   0   C   0
 * 
 * Nr     1   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     2   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * Nr     3   s     Parity 0 even   R  -1  C   2 -->  R   0  C   2
 * Nr     4   s     Parity 0 even   R   0  C   2 -->  R   1  C   2
 * 
 * 
 * row = 1
 * col = 2
 *       3
 * 
 * ------------------------------------------------------------------------------
 * Directions = se,sw,se,sw,sw
 * 
 * Nr     0         parity 0 even   R   0   C   0
 * 
 * Nr     1   se    Parity 0 even   R   0  C   0 -->  R   0  C   1
 * Nr     2   sw    Parity 1 odd    R   0  C   1 -->  R   1  C   0
 * Nr     3   se    Parity 0 even   R   1  C   0 -->  R   1  C   1
 * Nr     4   sw    Parity 1 odd    R   1  C   1 -->  R   2  C   0
 * Nr     5   sw    Parity 0 even   R   2  C   0 -->  R   2  C  -1
 * 
 * 
 * row = 2
 * col = 1
 *       3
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
    testHexagon( "ne,ne,ne", 3 );
    testHexagon( "ne,ne,sw,sw", 0 );
    testHexagon( "ne,ne,s,s", 2 );
    testHexagon( "se,sw,se,sw,sw", 3 );

    System.exit( 0 );
  }

  private static void testHexagon( String pString, int pExpectedSteps )
  {
    wl( "" );
    wl( "------------------------------------------------------------------------------" );
    wl( "Directions = " + pString );

    List< String > list_directions = Arrays.stream( pString.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    long step_counter = 0;

    long start_row    = 0;
    long start_col    = 0;

    long grid_row     = start_row;
    long grid_col     = start_col;

    int parityd = (int) ( grid_col & 1 );

    wl( "" );
    wl( String.format( "Nr %5d   %-3s   parity %1d %-4s   R %3d   C %3d", step_counter, "", parityd, ( parityd == COLUMN_IS_EVEN ? "even" : "odd" ), grid_row, grid_col ) );
    wl( "" );

    for ( String input_str : list_directions )
    {
      step_counter++;

      long old_row = grid_row;
      long old_col = grid_col;

      /*
       * Calculate the parity.
       * If bit 1 is set, the column is odd
       * If bit 1 is clear, the number is even
       * 
       * https://www.geeksforgeeks.org/java/java-program-to-check-if-a-given-integer-is-odd-or-even/
       * 
       */
      int parity = (int) ( grid_col & 1 );

      //int parity = ( grid_col % 2 == 0 ) ? COLUMN_IS_EVEN : COLUMN_IS_ODD;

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

      wl( String.format( "Nr %5d   %-3s   Parity %1d %-4s   R %3d  C %3d -->  R %3d  C %3d", step_counter, input_str, parity, ( parity == COLUMN_IS_EVEN ? "even" : "odd" ), old_row, old_col, grid_row, grid_col ) );
    }

    wl( "" );
    wl( "" );
    wl( "row = " + ( Math.abs( start_row - grid_row ) ) );
    wl( "col = " + ( Math.abs( start_col - grid_col ) ) );
    wl( "      " + ( Math.abs( start_row - grid_row ) + Math.abs( start_col - grid_col ) ) );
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

