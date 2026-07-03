package de.ea234.aoc2017.day16;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <pre>
 * --- Day 16: Permutation Promenade ---
 * https://adventofcode.com/2017/day/16
 * 
 * https://www.reddit.com/r/adventofcode/comments/7k572l/2017_day_16_solutions/
 * 
 * 
 * 
 * Result Part        namdgkbhifpceloj
 * 
 * Count instructions 10000
 * 
 * debug_th = 160000
 * Step total          160000   repeat_count   159999  Proz 0,01600    dfkcealhoinbmjpg   Time 00:00:21:306   Time 00:00:21:306 
 * Step total          320000   repeat_count   319999  Proz 0,03200    ofmkhnbjpaigcedl   Time 00:00:42:083   Time 00:00:20:763 
 * Step total          480000   repeat_count   479999  Proz 0,04800    pfcmjigednalkhob   Time 00:01:06:821   Time 00:00:24:738 
 * Step total          640000   repeat_count   639999  Proz 0,06400    dfkcealhoinbmjpg   Time 00:01:31:659   Time 00:00:24:838 
 * Step total          800000   repeat_count   799999  Proz 0,08000    ofmkhnbjpaigcedl   Time 00:01:56:444   Time 00:00:24:785 
 * Step total          960000   repeat_count   959999  Proz 0,09600    pfcmjigednalkhob   Time 00:02:20:692   Time 00:00:24:248 
 * Step total         1120000   repeat_count  1119999  Proz 0,11200    dfkcealhoinbmjpg   Time 00:02:45:592   Time 00:00:24:900 
 * Step total         1280000   repeat_count  1279999  Proz 0,12800    ofmkhnbjpaigcedl   Time 00:03:10:618   Time 00:00:25:026 
 * Step total         1440000   repeat_count  1439999  Proz 0,14400    pfcmjigednalkhob   Time 00:03:35:628   Time 00:00:25:010 
 * </pre>
 */
public class Day16_PermutationPromenade
{
  private static final int INSTRUCTION_SPIN         = 1;

  private static final int INSTRUCTION_SWAP_PLACES  = 2;

  private static final int INSTRUCTION_SWAP_PARTNER = 3;

  public static void main( String[] args )
  {
    String test_input = "s1,x3/4,pe/b";

    //calculatePart01( test_input, 1, true );

    calculatePart01( getListProd(), 1, false );

    //calculatePart02( getListProd(), 1_000_000_000, false );
    calculatePart01( getListProd(), 1_000_000_000, false );

    System.exit( 0 );
  }

  private static void calculatePart01( String pString, int pRepeat, boolean pKnzDebug )
  {
    List< String > converted_string_list = Arrays.stream( pString.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    long time_start = System.currentTimeMillis();

    calculate01( converted_string_list, pRepeat, pKnzDebug );

    wl( " Time %s  " + getDebugLaufzeit( System.currentTimeMillis() - time_start ) );
  }

  private static void calculate01( List< String > pListInput, int pRepeat, boolean pKnzDebug )
  {
    char[] pos_v_alt = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p' };

    int[] ascii_position = new int[ pos_v_alt.length ];
    int[] ascii_copy = new int[ pos_v_alt.length ];
    int[] ascii_lookup = new int[ 113 ];

    for ( int i = 0; i < pos_v_alt.length; i++ )
    {
      ascii_position[ i ] = pos_v_alt[ i ];

      ascii_lookup[ ascii_position[ i ] ] = i;
    }

    int instruction_count = pListInput.size();

    int[] vec_instruction = new int[ instruction_count ];
    int[] vec_parameter_1 = new int[ instruction_count ];
    int[] vec_parameter_2 = new int[ instruction_count ];

    int repeat_x_times = ( pRepeat <= 0 ? 1 : pRepeat );

    for ( int step_nr_cur = 0; step_nr_cur < instruction_count; step_nr_cur++ )
    {
      String input_str = pListInput.get( step_nr_cur );

      if ( !input_str.isBlank() )
      {
        if ( input_str.charAt( 0 ) == 's' )
        {
          vec_instruction[ step_nr_cur ] = INSTRUCTION_SPIN;

          int programm_count = Integer.parseInt( input_str.substring( 1 ).trim() );

          vec_parameter_1[ step_nr_cur ] = programm_count;
        }
        else if ( input_str.charAt( 0 ) == 'x' )
        {
          vec_instruction[ step_nr_cur ] = INSTRUCTION_SWAP_PLACES;

          vec_parameter_1[ step_nr_cur ] = Integer.parseInt( getString( input_str, "x", "/" ) );
          vec_parameter_2[ step_nr_cur ] = Integer.parseInt( right( input_str, "/" ).trim() );
        }
        else if ( input_str.charAt( 0 ) == 'p' )
        {
          vec_instruction[ step_nr_cur ] = INSTRUCTION_SWAP_PARTNER;

          vec_parameter_1[ step_nr_cur ] = (int) ( getString( input_str, "p", "/" ).charAt( 0 ) );
          vec_parameter_2[ step_nr_cur ] = (int) ( right( input_str, "/" ).trim().charAt( 0 ) );
        }
        else
        {
          wl( "Unknown " + input_str );
        }
      }
    }

    long debug_total = 0;
    int debug_cnt = 0;

    int debug_th = repeat_x_times / ( repeat_x_times < 10_000 ? 233 : ( repeat_x_times < 100_000 ? 533 : ( repeat_x_times < 1_000_000 ? 733 : 1048 ) ) );

    if ( debug_th < 5 )
    {
      debug_th = 5;
    }
    else if ( debug_th > 160000 )
    {
      debug_th = 160000;
    }

    wl( "debug_th = " + debug_th );

    long time_start_debug = System.currentTimeMillis();

    long time_start_total = System.currentTimeMillis();

    for ( int repeat_count = 0; repeat_count < repeat_x_times; repeat_count++ )
    {
      debug_total++;

      debug_cnt++;

      if ( debug_cnt == debug_th )
      {
        double proz_repeat = ( 100.0 * ( (double) repeat_count ) ) / ( (double) repeat_x_times );

        wl( String.format( "Step total %15d   repeat_count %8d  Proz %03.5f    %s   Time %s   Time %s ", debug_total, repeat_count, proz_repeat, getResultString( ascii_position ), getDebugLaufzeit( System.currentTimeMillis() - time_start_total ), getDebugLaufzeit( System.currentTimeMillis() - time_start_debug ) ) );

        debug_cnt = 0;

        time_start_debug = System.currentTimeMillis();
      }

      for ( int step_nr_cur = 0; step_nr_cur < instruction_count; step_nr_cur++ )
      {
        if ( vec_instruction[ step_nr_cur ] == INSTRUCTION_SPIN )
        {
          int index_source = 16 - vec_parameter_1[ step_nr_cur ];

          for ( int i = 0; i < pos_v_alt.length; i++ )
          {
            ascii_copy[ i ] = ascii_position[ i ];
          }

          int index_insert = 0;

          while ( index_insert < 16 )
          {
            ascii_position[ index_insert ] = ascii_copy[ index_source ];

            ascii_lookup[ ascii_position[ index_insert ] ] = index_insert;

            index_source++;

            if ( index_source == ascii_position.length )
            {
              index_source = 0;
            }

            index_insert++;
          }
        }
        else if ( vec_instruction[ step_nr_cur ] == INSTRUCTION_SWAP_PLACES )
        {
          int x_temp = ascii_position[ vec_parameter_1[ step_nr_cur ] ];

          ascii_position[ vec_parameter_1[ step_nr_cur ] ] = ascii_position[ vec_parameter_2[ step_nr_cur ] ];

          ascii_position[ vec_parameter_2[ step_nr_cur ] ] = x_temp;

          ascii_lookup[ ascii_position[ vec_parameter_1[ step_nr_cur ] ] ] = vec_parameter_1[ step_nr_cur ];
          ascii_lookup[ ascii_position[ vec_parameter_2[ step_nr_cur ] ] ] = vec_parameter_2[ step_nr_cur ];
        }
        else if ( vec_instruction[ step_nr_cur ] == INSTRUCTION_SWAP_PARTNER )
        {
          int programm_position_a = ascii_lookup[ vec_parameter_1[ step_nr_cur ] ];

          int programm_position_b = ascii_lookup[ vec_parameter_2[ step_nr_cur ] ];

          int x_temp = ascii_position[ programm_position_a ];

          ascii_position[ programm_position_a ] = ascii_position[ programm_position_b ];

          ascii_position[ programm_position_b ] = x_temp;

          ascii_lookup[ ascii_position[ programm_position_a ] ] = programm_position_a;
          ascii_lookup[ ascii_position[ programm_position_b ] ] = programm_position_b;
        }
      }
    }

    wl( "" );
    wl( "Result Part        " + getResultString( ascii_position ) );
    wl( "" );
    wl( "Count instructions " + instruction_count );
  }

  private static String getResultString( int[] pos_v )
  {
    StringBuilder result_string = new StringBuilder();

    for ( int cur_char : pos_v )
    {
      result_string.append( (char) cur_char );
    }

    return result_string.toString();
  }

  private static String getListProd()
  {
    String string_array = null;

    String datei_input = "/mnt/hd4tbb/daten/zdownload/advent_of_code_2017__day16_input.txt";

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

  /**
   * <pre>
   * Sucht in pString die Start- und die Endzeichenfolge und gibt den 
   * "eingeschlossenen" Teilstring zurueck. 
   * 
   * Es wird ein String zurueckgeben, wenn die Start- und Endzeichenfolge 
   * gefunden wurden und hintereinander stehen. Es erfolgt keine automatische
   * Umkehrung, wenn der Start hinter dem Ende gefunden wird.  
   * In allen anderen Faellen wird null zurueckgegeben. 
   * 
   * FkString.Mid( "1234567890", "5", "6" )                                = ""
   * FkString.Mid( "1234567890", "6", "5" )                                = null
   * FkString.Mid( "1234567890", "4", "7" )                                = "56"
   * FkString.Mid( "1234567890", "3", "8" )                                = "4567"
   * 
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Zwei",  "Fuenf"  )  = " Drei Vier "
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Fuenf", "Zwei"   )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Zwei",  "Neun"   )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Null",  "Fuenf"  )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Null",  "Neun"   )  = null
   * FkString.Mid( null,                              "Zwei",  "Fuenf"  )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", null,    "Fuenf"  )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Zwei",  null     )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", null,    null     )  = null
   * FkString.Mid( "Eins Zwei Drei Vier Fuenf Sechs", "Sechs", "Fuenf"  )  = null
   * </pre>
   * 
   * @param pString der String mit dem herauszutrennenden Teilstring
   * @param pAbString Suchzeichenfolge fuer den Start
   * @param pBisString Suchzeichenfolge fuer das Ende
   * @return den Teilstring, wenn Start und Ende gefunden wurden, sonst null
   */
  private static String getString( String pString, String pAbString, String pBisString )
  {
    /*
     * Pruefung: Sind die Parameter ungleich null?
     */
    if ( ( pString != null ) && ( pAbString != null ) && ( pBisString != null ) )
    {
      /*
       * Position der Startzeichenfolge suchen.
       */
      int ab_position = pString.indexOf( pAbString );

      /*
       * Pruefung: Startzeichenfolge gefunden?
       * Wurde die Startzeichenfolge nicht gefunden, bekommt der Aufrufer "null" zurueck.
       */
      if ( ab_position >= 0 )
      {
        /* 
         * Wurde die Startzeichenfolge gefunden, muss die Ab-Position um die 
         * Laenge der Startzeichenfolge erhoeht werden. Die Startzeichenfolge 
         * ist nicht Bestandteil der Rueckgabe.  
         */
        ab_position += pAbString.length();

        /*
         * Die Bis-Zeichenfolge wird ab der Ab-Positon gesucht.
         */
        int bis_position = pString.indexOf( pBisString, ab_position );

        /*
         * Pruefung: Bis-Zeichenfolge gefunden?
         * Wurde zwar die Startzeichenfolge gefunden, aber die Bis-Zeichenfolge 
         * nicht im Suchstring enthalten ist, bekommt der Aufrufer ebenfalls null zurueck.
         */
        if ( bis_position >= 0 )
        {
          /*
           * Rueckgabe des eingeschlossenen Strings
           */
          return pString.substring( ab_position, bis_position );
        }
      }
    }

    /*
     * Als Standardrueckgabe wird eine null-Referenz zurueckgegeben. 
     */
    return null;
  }

  /**
   * <pre>
   * Liefert von pString alle Zeichen bis zum ersten Vorkommen des Trennzeichens von rechts.
   * 
   * FkString.right( "ABC.DEF.GHI.JKL",   "." ) = JKL
   * FkString.right( "ABC.DEF.GHI.JKL", "DEF" ) = ".GHI.JKL"
   * FkString.right( "ABC.DEF.GHI.JKL",   "A" ) = "BC.DEF.GHI.JKL"
   * FkString.right( "ABC.DEF.GHI.JKL",  "KL" ) = ""
   * 
   * Trennzeichen ist null oder wird nicht gefunden = Rueckgabe Eingabestring
   * 
   * FkString.right( "ABC.DEF.GHI.JKL", "XYZ" ) = "ABC.DEF.GHI.JKL"
   * FkString.right( "ABC.DEF.GHI.JKL",  null ) = "ABC.DEF.GHI.JKL"
   *  
   * </pre>
   * 
   * @param pString der String 
   * @param pTrennzeichen das Trennzeichen (oder Trennstring)
   * @return den sich ergebenden String bis zur Fundstelle des Trennzeichens
   */
  private static String right( String pString, String pTrennzeichen )
  {
    /*
     * Es wird die Variable "pos_trennzeichen" deklariert und 
     * mit -1 vorbelegt. 
     */
    int pos_trennzeichen = -1;

    /*
     * Pruefung: Sind beide Parameter ungleich "null" ?
     * 
     * Wenn beide Parameter ungleich "null" sind, wird die 
     * letzte Position des Trennzeichens gesucht. Das 
     * Ergebnis wird in der Variablen "pos_trennzeichen"
     * gespeichert.
     */
    if ( ( pString != null ) && ( pTrennzeichen != null ) )
    {
      pos_trennzeichen = pString.lastIndexOf( pTrennzeichen );
    }

    /*
     * Wurde das Trennzeichen nicht gefunden, kann das Ergebnis nur 
     * der EingabeString sein. Ist der Eingabestring selber null 
     * erhaelt der Aufrufer "null" zurueck.
     */
    if ( pos_trennzeichen == -1 )
    {
      return pString;
    }

    /*
     * Wurde das Trennzeichen gefunden 
     */
    return pString.substring( pos_trennzeichen + pTrennzeichen.length(), pString.length() );
  }

  private static String getDebugLaufzeit( long pAnzahlMillisekunden )
  {
    long zeit_differenz_betrag = pAnzahlMillisekunden;

    long m_laufzeit_stunden = 0;
    long m_laufzeit_minuten = 0;
    long m_laufzeit_sekunden = 0;
    long m_laufzeit_milli_s = 0;

    if ( zeit_differenz_betrag > 0 )
    {
      m_laufzeit_milli_s = (long) ( zeit_differenz_betrag % 1000 );

      zeit_differenz_betrag /= 1000;

      m_laufzeit_sekunden = (long) ( zeit_differenz_betrag % 60 );

      zeit_differenz_betrag /= 60;

      m_laufzeit_minuten = (long) ( zeit_differenz_betrag % 60 );

      m_laufzeit_stunden = (long) zeit_differenz_betrag / 60;
    }

    return ( m_laufzeit_stunden < 10 ? "0" : "" ) + m_laufzeit_stunden + ":" + ( m_laufzeit_minuten < 10 ? "0" : "" ) + m_laufzeit_minuten + ":" + ( m_laufzeit_sekunden < 10 ? "0" : "" ) + m_laufzeit_sekunden + ":" + ( m_laufzeit_milli_s < 10 ? "00" : ( m_laufzeit_milli_s < 100 ? "0" : "" ) ) + m_laufzeit_milli_s;
  }

}
