package de.ea234.aoc2017.day16;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * <pre>
 * --- Day 16: Permutation Promenade ---
 * https://adventofcode.com/2017/day/16
 * 
 * https://www.reddit.com/r/adventofcode/comments/7k572l/2017_day_16_solutions/
 * 
 * 
 * List abcdefghijklmnop seen on move nr 0 offset 30
 * 
 * 
 * nr0000=abcdefghijklmnop
 * nr0001=paedcbfghijklmno
 * nr0002=opadbcefghijklmn
 * nr0003=nopdaecbfghijklm
 * nr0004=mnodpabcefghijkl
 * nr0005=lmndopaecbfghijk
 * nr0006=klmdnopabcefghij
 * nr0007=jkldmnopaecbfghi
 * nr0008=ijkdlmnopabcefgh
 * nr0009=hijdklmnopaecbfg
 * nr0010=ghidjklmnopabcef
 * nr0011=fghdijklmnopaecb
 * nr0012=efgdhijklmnopabc
 * nr0013=cbfdghijklmnopae
 * nr0014=bcedfghijklmnopa
 * nr0015=aecdbfghijklmnop
 * nr0016=pabdcefghijklmno
 * nr0017=opadecbfghijklmn
 * nr0018=nopdabcefghijklm
 * nr0019=mnodpaecbfghijkl
 * nr0020=lmndopabcefghijk
 * nr0021=klmdnopaecbfghij
 * nr0022=jkldmnopabcefghi
 * nr0023=ijkdlmnopaecbfgh
 * nr0024=hijdklmnopabcefg
 * nr0025=ghidjklmnopaecbf
 * nr0026=fghdijklmnopabce
 * nr0027=bfgdhijklmnopaec
 * nr0028=cefdghijklmnopab
 * nr0029=ecbdfghijklmnopa
 * 
 * Count instructions 3
 * period_interval    30
 * period_remainder   10
 * 
 * Result Part 01     paedcbfghijklmno
 * Result Part 02     ghidjklmnopabcef
 * 
 * ----------------------------------------------------------------------------
 * 
 * List abcdefghijklmnop seen on move nr 0 offset 60
 * 
 * 
 * nr0000=abcdefghijklmnop
 * nr0001=namdgkbhifpceloj
 * nr0002=jlfmgkchaionepdb
 * nr0003=aofblkcedinhmjpg
 * nr0004=ihmbefcndojpalkg
 * nr0005=iklmepbcdfojagnh
 * nr0006=kcloednpafihmgjb
 * nr0007=admolnejpfighckb
 * nr0008=aekmnjpcfodghlib
 * nr0009=afkcbdjgnpoemlih
 * nr0010=kbmcpiegjaohdlfn
 * nr0011=paemjigbfnohdckl
 * nr0012=olefbagcijdhmnkp
 * nr0013=nomfgdlciapebhkj
 * nr0014=jhamgdecoiknbpfl
 * nr0015=okalhdebfincmjpg
 * nr0016=icmlbaenfkjpohdg
 * nr0017=idhmbplefakjognc
 * nr0018=dehkbfnpoaicmgjl
 * nr0019=ofmkhnbjpaigcedl
 * nr0020=obdmnjpeakfgchil
 * nr0021=oadelfjgnpkbmhic
 * nr0022=dlmepibgjokcfhan
 * nr0023=pobmjiglankcfedh
 * nr0024=khbalogeijfcmndp
 * nr0025=nkmagfheiopblcdj
 * nr0026=jcomgfbekidnlpah
 * nr0027=kdohcfblainemjpg
 * nr0028=iemhlobnadjpkcfg
 * nr0029=ifcmlphbaodjkgne
 * nr0030=fbcdlanpkoiemgjh
 * nr0031=kamdcnljpoigebfh
 * nr0032=klfmnjpbodagecih
 * nr0033=kofbhajgnpdlmcie
 * nr0034=fhmbpilgjkdeacon
 * nr0035=pklmjighondeabfc
 * nr0036=dclohkgbijaemnfp
 * nr0037=ndmogacbikplhefj
 * nr0038=jekmgalbdifnhpoc
 * nr0039=dfkcealhoinbmjpg
 * nr0040=ibmchklnofjpdeag
 * nr0041=iaemhpclokfjdgnb
 * nr0042=alefhonpdkibmgjc
 * nr0043=domfenhjpkigblac
 * nr0044=dhamnjplkfogbeic
 * nr0045=dkalcojgnpfhmeib
 * nr0046=acmlpihgjdfboekn
 * nr0047=pdhmjigcknfbolae
 * nr0048=fehkcdglijobmnap
 * nr0049=nfmkgoelidphcbaj
 * nr0050=jbdmgohlfiancpke
 * nr0051=fadebohckinlmjpg
 * nr0052=ilmecdhnkajpfbog
 * nr0053=iobmcpehkdajfgnl
 * nr0054=ohbacknpfdilmgje
 * nr0055=fkmabncjpdiglhoe
 * nr0056=fcomnjphdakglbie
 * nr0057=fdohekjgnpacmbil
 * nr0058=oemhpicgjfalkbdn
 * nr0059=pfcmjigednalkhob
 * 
 * Count instructions 10000
 * period_interval    60
 * period_remainder   40
 * 
 * Result Part 01     namdgkbhifpceloj
 * Result Part 02     ibmchklnofjpdeag
 *  
 * </pre>
 */
public class Day16_PermutationPromenade
{
  public static void main( String[] args )
  {
    calculatePart01( "s1,x3/4,pe/b" );

    calculatePart01( getListProd()  );

    System.exit( 0 );
  }

  private static void calculatePart01( String pString )
  {
    List< String > instruction_list = Arrays.stream( pString.split( "," ) ).map( String::trim ).collect( Collectors.toList() );

    String result_part_01 = "";

    int period_interval = -1;

    char[] pgm_positions = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p' };

    HashMap< String, Integer > hash_map_pgm_order = new HashMap< String, Integer >();

    hash_map_pgm_order.put( getResultString( pgm_positions ), Integer.valueOf( 0 ) );

    int repeat_x_times = 300;

    for ( int repeat_count = 1; repeat_count < repeat_x_times; repeat_count++ )
    {
      for ( String input_str : instruction_list )
      {
        if ( !input_str.isBlank() )
        {
          if ( input_str.charAt( 0 ) == 's' )
          {
            int programm_count = Integer.parseInt( input_str.substring( 1 ).trim() );

            int index_source = 16 - programm_count;

            char[] pos_v_kopie = pgm_positions.clone();

            int index_insert = 0;

            while ( index_insert < 16 )
            {
              pgm_positions[ index_insert ] = pos_v_kopie[ index_source ];

              index_source++;

              if ( index_source == pgm_positions.length )
              {
                index_source = 0;
              }

              index_insert++;
            }
          }
          else if ( input_str.charAt( 0 ) == 'x' )
          {
            int programm_position_a = Integer.parseInt( getString( input_str, "x", "/" ) );

            int programm_position_b = Integer.parseInt( right( input_str, "/" ).trim() );

            char x_temp = pgm_positions[ programm_position_a ];

            pgm_positions[ programm_position_a ] = pgm_positions[ programm_position_b ];

            pgm_positions[ programm_position_b ] = x_temp;
          }
          else if ( input_str.charAt( 0 ) == 'p' )
          {
            char programm_name_a = getString( input_str, "p", "/" ).charAt( 0 );

            char programm_name_b = right( input_str, "/" ).trim().charAt( 0 );

            int programm_position_a = getProgrammNameIndex( pgm_positions, programm_name_a );

            if ( programm_position_a == -1 )
            {
              programm_position_a = getProgrammNameIndex( pgm_positions, programm_name_a );
            }

            int programm_position_b = getProgrammNameIndex( pgm_positions, programm_name_b );

            if ( programm_position_b == -1 )
            {
              programm_position_b = getProgrammNameIndex( pgm_positions, programm_name_b );
            }

            char x_temp = pgm_positions[ programm_position_a ];

            pgm_positions[ programm_position_a ] = pgm_positions[ programm_position_b ];

            pgm_positions[ programm_position_b ] = x_temp;
          }
          else
          {
            wl( "Unknown " + input_str );
          }
        }
      }

      String pgm_positions_new = getResultString( pgm_positions );

      if ( repeat_count == 1 )
      {
        result_part_01 = pgm_positions_new;
      }

      Integer seen_on_move = hash_map_pgm_order.get( pgm_positions_new );

      if ( seen_on_move != null )
      {
        wl( "List " + pgm_positions_new + " seen on move nr " + seen_on_move.intValue() + " offset " + ( repeat_count - seen_on_move.intValue() ) );

        period_interval = ( repeat_count - seen_on_move.intValue() );

        break;
      }

      hash_map_pgm_order.put( pgm_positions_new, Integer.valueOf( repeat_count ) );
    }

    long one_billion = 1_000_000_000;

    long period_remainder = one_billion % period_interval;

    Properties props_pgm_positions = new Properties();

    for ( Map.Entry< String, Integer > entry : hash_map_pgm_order.entrySet() )
    {
      props_pgm_positions.setProperty( "nr_" + String.format( "%04d", entry.getValue() ), entry.getKey() );
    }

    TreeMap< String, String > sorted = new TreeMap<>();

    for ( String key : props_pgm_positions.stringPropertyNames() )
    {
      sorted.put( key, props_pgm_positions.getProperty( key ) );
    }

    wl( "" );
    wl( "" );

    for ( Map.Entry< String, String > cur_entry : sorted.entrySet() )
    {
      wl( cur_entry.getKey() + "=" + cur_entry.getValue() );
    }

    String result_part_02 = props_pgm_positions.getProperty( "nr_" + String.format( "%04d", period_remainder ) );

    wl( "" );
    wl( "Count instructions " + instruction_list.size() );
    wl( "period_interval    " + period_interval         );
    wl( "period_remainder   " + period_remainder        );
    wl( "" );
    wl( "Result Part 01     " + result_part_01 );
    wl( "Result Part 02     " + result_part_02 );
    wl( "" );
  }

  private static int getProgrammNameIndex( char[] pos_v, char pValue )
  {
    for ( int index = 0; index < pos_v.length; index++ )
    {
      if ( pos_v[ index ] == pValue )
      {
        return index;
      }
    }

    return -1;
  }

  private static String getResultString( char[] pos_v )
  {
    StringBuilder result_string = new StringBuilder();

    for ( char cur_char : pos_v )
    {
      result_string.append( cur_char );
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
}
