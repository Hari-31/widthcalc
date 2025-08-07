package com.example.widthcalc;

import java.util.HashMap;
import java.util.Map;

public class LetterSpacingData {
	public static final Map<Character, Spacing> SERIES_C = new HashMap<>();
    public static final Map<Character, Spacing> SERIES_D = new HashMap<>();

    static {
    	// Seriec C
    	// Uppercase A–Z
        SERIES_C.put('A', new Spacing(0.240, 5.122, 0.240));
        SERIES_C.put('B', new Spacing(0.880, 4.482, 0.480));
        SERIES_C.put('C', new Spacing(0.720, 4.482, 0.720));
        SERIES_C.put('D', new Spacing(0.880, 4.482, 0.720));
        SERIES_C.put('E', new Spacing(0.880, 4.082, 0.480));
        SERIES_C.put('F', new Spacing(0.880, 4.082, 0.240));
        SERIES_C.put('G', new Spacing(0.720, 4.482, 0.720));
        SERIES_C.put('H', new Spacing(0.880, 4.482, 0.880));
        SERIES_C.put('I', new Spacing(0.880, 1.120, 0.880));
        SERIES_C.put('J', new Spacing(0.240, 4.082, 0.880));
        SERIES_C.put('K', new Spacing(0.880, 4.482, 0.480));
        SERIES_C.put('L', new Spacing(0.880, 4.082, 0.240));
        SERIES_C.put('M', new Spacing(0.880, 5.284, 0.880));
        SERIES_C.put('N', new Spacing(0.880, 4.482, 0.880));
        SERIES_C.put('O', new Spacing(0.720, 4.722, 0.720));
        SERIES_C.put('P', new Spacing(0.880, 4.482, 0.720));
        SERIES_C.put('Q', new Spacing(0.720, 4.722, 0.720));
        SERIES_C.put('R', new Spacing(0.880, 4.482, 0.480));
        SERIES_C.put('S', new Spacing(0.480, 4.482, 0.480));
        SERIES_C.put('T', new Spacing(0.240, 4.082, 0.240));
        SERIES_C.put('U', new Spacing(0.880, 4.482, 0.880));
        SERIES_C.put('V', new Spacing(0.240, 4.962, 0.240));
        SERIES_C.put('W', new Spacing(0.240, 6.084, 0.240));
        SERIES_C.put('X', new Spacing(0.240, 4.722, 0.240));
        SERIES_C.put('Y', new Spacing(0.240, 5.122, 0.240));
        SERIES_C.put('Z', new Spacing(0.480, 4.482, 0.480));

        // Lowercase a–z
        SERIES_C.put('a', new Spacing(0.320, 3.842, 0.640));
        SERIES_C.put('b', new Spacing(0.720, 4.082, 0.480));
        SERIES_C.put('c', new Spacing(0.480, 4.002, 0.240));
        SERIES_C.put('d', new Spacing(0.480, 4.082, 0.720));
        SERIES_C.put('e', new Spacing(0.480, 4.082, 0.320));
        SERIES_C.put('f', new Spacing(0.320, 2.480, 0.160));
        SERIES_C.put('g', new Spacing(0.480, 4.082, 0.720));
        SERIES_C.put('h', new Spacing(0.720, 4.082, 0.640));
        SERIES_C.put('i', new Spacing(0.720, 1.120, 0.720));
        SERIES_C.put('j', new Spacing(0.000, 2.320, 0.720));
        SERIES_C.put('k', new Spacing(0.720, 4.322, 0.160));
        SERIES_C.put('l', new Spacing(0.720, 1.120, 0.720));
        SERIES_C.put('m', new Spacing(0.720, 6.724, 0.640));
        SERIES_C.put('n', new Spacing(0.720, 4.082, 0.640));
        SERIES_C.put('o', new Spacing(0.480, 4.082, 0.480));
        SERIES_C.put('p', new Spacing(0.720, 4.082, 0.480));
        SERIES_C.put('q', new Spacing(0.480, 4.082, 0.720));
        SERIES_C.put('r', new Spacing(0.720, 2.642, 0.160));
        SERIES_C.put('s', new Spacing(0.320, 3.352, 0.240));
        SERIES_C.put('t', new Spacing(0.080, 2.882, 0.080));
        SERIES_C.put('u', new Spacing(0.640, 4.082, 0.720));
        SERIES_C.put('v', new Spacing(0.160, 4.722, 0.160));
        SERIES_C.put('w', new Spacing(0.160, 7.524, 0.160));
        SERIES_C.put('x', new Spacing(0.000, 5.202, 0.000));
        SERIES_C.put('y', new Spacing(0.160, 4.952, 0.160));
        SERIES_C.put('z', new Spacing(0.240, 3.352, 0.240));
        
        //digits
        SERIES_C.put('1', new Spacing(0.720, 1.630, 0.880));
        SERIES_C.put('2', new Spacing(0.480, 4.482, 0.480));
        SERIES_C.put('3', new Spacing(0.480, 4.482, 0.480));
        SERIES_C.put('4', new Spacing(0.240, 4.952, 0.720));
        SERIES_C.put('5', new Spacing(0.480, 4.482, 0.480));
        SERIES_C.put('6', new Spacing(0.720, 4.482, 0.720));
        SERIES_C.put('7', new Spacing(0.240, 4.482, 0.720));
        SERIES_C.put('8', new Spacing(0.480, 4.482, 0.480));
        SERIES_C.put('9', new Spacing(0.480, 4.482, 0.480));
        SERIES_C.put('0', new Spacing(0.720, 4.722, 0.720));
        
        //Space
        SERIES_C.put(' ', new Spacing(0.240, 2.802, 0.240));
        
        // Sereies D
        SERIES_D.put('A', new Spacing(0.240, 6.804, 0.240));
        SERIES_D.put('B', new Spacing(0.960, 5.446, 0.400));
        SERIES_D.put('C', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('D', new Spacing(0.960, 5.446, 0.800));
        SERIES_D.put('E', new Spacing(0.960, 4.962, 0.400));
        SERIES_D.put('F', new Spacing(0.960, 4.962, 0.240));
        SERIES_D.put('G', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('H', new Spacing(0.960, 5.446, 0.960));
        SERIES_D.put('I', new Spacing(0.960, 1.280, 0.960));
        SERIES_D.put('J', new Spacing(0.240, 5.122, 0.960));
        SERIES_D.put('K', new Spacing(0.960, 5.604, 0.400));
        SERIES_D.put('L', new Spacing(0.960, 4.962, 0.240));
        SERIES_D.put('M', new Spacing(0.960, 6.244, 0.960));
        SERIES_D.put('N', new Spacing(0.960, 5.446, 0.960));
        SERIES_D.put('O', new Spacing(0.800, 5.684, 0.800));
        SERIES_D.put('P', new Spacing(0.960, 5.446, 0.240));
        SERIES_D.put('Q', new Spacing(0.800, 5.684, 0.800));
        SERIES_D.put('R', new Spacing(0.960, 5.446, 0.400));
        SERIES_D.put('S', new Spacing(0.400, 5.446, 0.400));
        SERIES_D.put('T', new Spacing(0.240, 4.962, 0.240));
        SERIES_D.put('U', new Spacing(0.960, 5.446, 0.960));
        SERIES_D.put('V', new Spacing(0.240, 6.084, 0.240));
        SERIES_D.put('W', new Spacing(0.240, 7.124, 0.240));
        SERIES_D.put('X', new Spacing(0.400, 5.446, 0.400));
        SERIES_D.put('Y', new Spacing(0.240, 6.884, 0.240));
        SERIES_D.put('Z', new Spacing(0.400, 5.446, 0.400));
        
        //Lowercase
        SERIES_D.put('a', new Spacing(0.400, 4.562, 0.720));
        SERIES_D.put('b', new Spacing(0.800, 4.802, 0.480));
        SERIES_D.put('c', new Spacing(0.480, 4.722, 0.240));
        SERIES_D.put('d', new Spacing(0.480, 4.802, 0.800));
        SERIES_D.put('e', new Spacing(0.480, 4.722, 0.320));
        SERIES_D.put('f', new Spacing(0.320, 2.882, 0.160));
        SERIES_D.put('g', new Spacing(0.480, 4.802, 0.800));
        SERIES_D.put('h', new Spacing(0.800, 4.722, 0.720));
        SERIES_D.put('i', new Spacing(0.800, 1.280, 0.800));
        SERIES_D.put('j', new Spacing(0.000, 2.642, 0.800));
        SERIES_D.put('k', new Spacing(0.800, 5.122, 0.160));
        SERIES_D.put('l', new Spacing(0.800, 1.280, 0.800));
        SERIES_D.put('m', new Spacing(0.800, 7.926, 0.720));
        SERIES_D.put('n', new Spacing(0.800, 4.722, 0.720));
        SERIES_D.put('o', new Spacing(0.480, 4.882, 0.480));
        SERIES_D.put('p', new Spacing(0.800, 4.802, 0.480));
        SERIES_D.put('q', new Spacing(0.480, 4.802, 0.800));
        SERIES_D.put('r', new Spacing(0.800, 3.042, 0.160));
        SERIES_D.put('s', new Spacing(0.320, 3.762, 0.240));
        SERIES_D.put('t', new Spacing(0.080, 3.202, 0.080));
        SERIES_D.put('u', new Spacing(0.720, 4.722, 0.800));
        SERIES_D.put('v', new Spacing(0.160, 5.684, 0.160));
        SERIES_D.put('w', new Spacing(0.160, 9.046, 0.160));
        SERIES_D.put('x', new Spacing(0.000, 6.244, 0.000));
        SERIES_D.put('y', new Spacing(0.160, 6.004, 0.160));
        SERIES_D.put('z', new Spacing(0.240, 4.002, 0.240));

        // Digits 0–9
        SERIES_D.put('1', new Spacing(0.800, 2.000, 0.960));
        SERIES_D.put('2', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('3', new Spacing(1.440, 5.446, 0.800));
        SERIES_D.put('4', new Spacing(0.160, 6.004, 0.960));
        SERIES_D.put('5', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('6', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('7', new Spacing(0.560, 5.446, 0.560));
        SERIES_D.put('8', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('9', new Spacing(0.800, 5.446, 0.800));
        SERIES_D.put('0', new Spacing(0.800, 5.684, 0.800));

        // Hyphen
        SERIES_D.put(' ', new Spacing(0.240, 2.802, 0.240));
     }
    

}
