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
 *  /     \    se /     \   J   /     \   H   /     \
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
 *                /     \   J   /     \   H   /     \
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
row = 2
col = 5 % 2 = 1
      5 div 2 = 2
      
      5 + 2 = 7 - 2
       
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
 * A -> I = R1C-3 -> R-1C2 = 6
 * 
 * 
 * ------------------------------------------------------------------------------
 *
 * 
 * Columns the same, distance difference between the rows
 * 
 * A -> D = R1C-3 -> R1C3  = 6
 * 
 * if ( col_a == col_b )  distance = ABS( row_a - row_b )
 *
 * Directions = n,n,n
 * 
 * Nr     0         parity 0 even   R   1  C   2
 * 
 * Nr     1   n     Parity 0 even   R   1  C   2 -->  R   0  C   2
 * Nr     2   n     Parity 0 even   R   0  C   2 -->  R  -1  C   2
 * Nr     3   n     Parity 0 even   R  -1  C   2 -->  R  -2  C   2
 * 
 * distance_value = 3
 * 
 * 
 * ------------------------------------------------------------------------------
 *
 * 
 * Rows the same, distance difference between the columns
 * 
 * E -> I = R1C2 -> R-1C2  = 2
 * 
 * if ( row_a == row_b )  distance = ABS( col_a - col_b )
 * 
 * 
 * Directions = ne,se,ne,se,ne,se
 * 
 * Nr     0         parity 1 odd    R   1  C  -3
 * 
 * Nr     1   ne    Parity 1 odd    R   1  C  -3 -->  R   1  C  -2
 * Nr     2   se    Parity 0 even   R   1  C  -2 -->  R   1  C  -1
 * Nr     3   ne    Parity 1 odd    R   1  C  -1 -->  R   1  C   0
 * Nr     4   se    Parity 0 even   R   1  C   0 -->  R   1  C   1
 * Nr     5   ne    Parity 1 odd    R   1  C   1 -->  R   1  C   2
 * Nr     6   se    Parity 0 even   R   1  C   2 -->  R   1  C   3
 * 
 * distance_value = 6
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
    testHexagon( "ne,ne,ne", 3, 0, 0 );
    testHexagon( "ne,ne,sw,sw", 0, 0, 0 );
    testHexagon( "ne,ne,s,s", 2, 0, 0 );
    testHexagon( "se,sw,se,sw,sw", 3, 0, 0 );

    testHexagon( "n,n,n", 3, 1, 2 ); // Endcol = Startcol
    testHexagon( "ne,se,ne,se,ne,se", 6, 1, -3 ); // Endrow = Startrow

    testHexagon( "ne,ne,se,ne,n,ne", 5, 1, -3 ); // A -> I
    testHexagon( "ne,ne,ne,ne,ne", 5, 1, -3 ); // A -> I

    System.exit( 0 );
  }

  private static void testHexagon( String pString, int pExpectedSteps, long pStartRow, long pStartCol )
  {
    wl( "" );
    wl( "------------------------------------------------------------------------------" );
    wl( "Directions     = " + pString );
    wl( "pExpectedSteps = " + pExpectedSteps );

    List< String > list_directions = Arrays.stream( pString.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    long step_counter = 0;

    long start_row = pStartRow;
    long start_col = pStartCol;

    long grid_row = start_row;
    long grid_col = start_col;

    int parityd = (int) ( grid_col & 1 );

    wl( "" );
    wl( String.format( "Nr %5d   %-3s   parity %1d %-4s   R %3d  C %3d", step_counter, "", parityd, ( parityd == COLUMN_IS_EVEN ? "even" : "odd" ), grid_row, grid_col ) );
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

    long distance_value = 0;

    long distance_row = Math.abs( start_row - grid_row );
    long distance_col = Math.abs( start_col - grid_col );

    long distance_mod_col = distance_col % 2;

    long distance_div_col = distance_col / 2;

    if ( start_col == grid_col )
    {
      distance_value = distance_row;
    }
    else if ( start_row == grid_row )
    {
      distance_value = distance_col;
    }
    else
    {
      distance_value = ( distance_row + distance_col ) - distance_div_col;

    }

    wl( "" );
    wl( "" );
    wl( String.format( "Distance Row   Start %4d   End %4d   Diff %4d", start_row, grid_row, distance_row ) );
    wl( String.format( "Distance Col   Start %4d   End %4d   Diff %4d", start_row, grid_row, distance_col ) );
    wl( "" );
    wl( "distance_mod_col = " + distance_mod_col );
    wl( "distance_div_col = " + distance_div_col );
    wl( "distance_value   = " + distance_value );
    wl( "" );
    wl( "distance_value = " + distance_value );
    wl( "" );
    wl( "check " + ( distance_value == pExpectedSteps ? " OK " : " #### ERR #### " ) );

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
/*
 * 
 * ------------------------------------------------------------------------------
 * Directions     = ne,ne,ne
 * pExpectedSteps = 3
 * 
 * Nr     0         parity 0 even   R   0  C   0
 * 
 * Nr     1   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     2   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * Nr     3   ne    Parity 0 even   R  -1  C   2 -->  R  -2  C   3
 * 
 * 
 * Distance Row   Start    0   End   -2   Diff    2
 * Distance Col   Start    0   End   -2   Diff    3
 * 
 * distance_mod_col = 1
 * distance_div_col = 1
 * distance_value   = 4
 * 
 * distance_value = 4
 * 
 * check  #### ERR #### 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = ne,ne,sw,sw
 * pExpectedSteps = 0
 * 
 * Nr     0         parity 0 even   R   0  C   0
 * 
 * Nr     1   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     2   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * Nr     3   sw    Parity 0 even   R  -1  C   2 -->  R  -1  C   1
 * Nr     4   sw    Parity 1 odd    R  -1  C   1 -->  R   0  C   0
 * 
 * 
 * Distance Row   Start    0   End    0   Diff    0
 * Distance Col   Start    0   End    0   Diff    0
 * 
 * distance_mod_col = 0
 * distance_div_col = 0
 * distance_value   = 0
 * 
 * distance_value = 0
 * 
 * check  OK 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = ne,ne,s,s
 * pExpectedSteps = 2
 * 
 * Nr     0         parity 0 even   R   0  C   0
 * 
 * Nr     1   ne    Parity 0 even   R   0  C   0 -->  R  -1  C   1
 * Nr     2   ne    Parity 1 odd    R  -1  C   1 -->  R  -1  C   2
 * Nr     3   s     Parity 0 even   R  -1  C   2 -->  R   0  C   2
 * Nr     4   s     Parity 0 even   R   0  C   2 -->  R   1  C   2
 * 
 * 
 * Distance Row   Start    0   End    1   Diff    1
 * Distance Col   Start    0   End    1   Diff    2
 * 
 * distance_mod_col = 0
 * distance_div_col = 1
 * distance_value   = 2
 * 
 * distance_value = 2
 * 
 * check  OK 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = se,sw,se,sw,sw
 * pExpectedSteps = 3
 * 
 * Nr     0         parity 0 even   R   0  C   0
 * 
 * Nr     1   se    Parity 0 even   R   0  C   0 -->  R   0  C   1
 * Nr     2   sw    Parity 1 odd    R   0  C   1 -->  R   1  C   0
 * Nr     3   se    Parity 0 even   R   1  C   0 -->  R   1  C   1
 * Nr     4   sw    Parity 1 odd    R   1  C   1 -->  R   2  C   0
 * Nr     5   sw    Parity 0 even   R   2  C   0 -->  R   2  C  -1
 * 
 * 
 * Distance Row   Start    0   End    2   Diff    2
 * Distance Col   Start    0   End    2   Diff    1
 * 
 * distance_mod_col = 1
 * distance_div_col = 0
 * distance_value   = 3
 * 
 * distance_value = 3
 * 
 * check  OK 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = n,n,n
 * pExpectedSteps = 3
 * 
 * Nr     0         parity 0 even   R   1  C   2
 * 
 * Nr     1   n     Parity 0 even   R   1  C   2 -->  R   0  C   2
 * Nr     2   n     Parity 0 even   R   0  C   2 -->  R  -1  C   2
 * Nr     3   n     Parity 0 even   R  -1  C   2 -->  R  -2  C   2
 * 
 * 
 * Distance Row   Start    1   End   -2   Diff    3
 * Distance Col   Start    1   End   -2   Diff    0
 * 
 * distance_mod_col = 0
 * distance_div_col = 0
 * distance_value   = 3
 * 
 * distance_value = 3
 * 
 * check  OK 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = ne,se,ne,se,ne,se
 * pExpectedSteps = 6
 * 
 * Nr     0         parity 1 odd    R   1  C  -3
 * 
 * Nr     1   ne    Parity 1 odd    R   1  C  -3 -->  R   1  C  -2
 * Nr     2   se    Parity 0 even   R   1  C  -2 -->  R   1  C  -1
 * Nr     3   ne    Parity 1 odd    R   1  C  -1 -->  R   1  C   0
 * Nr     4   se    Parity 0 even   R   1  C   0 -->  R   1  C   1
 * Nr     5   ne    Parity 1 odd    R   1  C   1 -->  R   1  C   2
 * Nr     6   se    Parity 0 even   R   1  C   2 -->  R   1  C   3
 * 
 * 
 * Distance Row   Start    1   End    1   Diff    0
 * Distance Col   Start    1   End    1   Diff    6
 * 
 * distance_mod_col = 0
 * distance_div_col = 3
 * distance_value   = 6
 * 
 * distance_value = 6
 * 
 * check  OK 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = ne,ne,se,ne,n,ne
 * pExpectedSteps = 5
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
 * 
 * Distance Row   Start    1   End   -1   Diff    2
 * Distance Col   Start    1   End   -1   Diff    5
 * 
 * distance_mod_col = 1
 * distance_div_col = 2
 * distance_value   = 5
 * 
 * distance_value = 5
 * 
 * check  OK 
 * 
 * ------------------------------------------------------------------------------
 * Directions     = ne,ne,ne,ne,ne
 * pExpectedSteps = 5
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
 * Distance Row   Start    1   End   -1   Diff    2
 * Distance Col   Start    1   End   -1   Diff    5
 * 
 * distance_mod_col = 1
 * distance_div_col = 2
 * distance_value   = 5
 * 
 * distance_value = 5
 * 
 * check  OK 
 */
