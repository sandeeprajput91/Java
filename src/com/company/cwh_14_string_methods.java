package com.company;

import java.sql.SQLOutput;

public class cwh_14_string_methods {
    public static void main(String[] args) {
        String name = "Sandeep";
        //System.out.println(name);

        // 1. String Method (name.length)
        int value = name.length();
        System.out.println(value);

        // 2. String Method (name.toLowerCase)
        String lString = name.toLowerCase();
        System.out.println(lString);

        // 3. String Method (name.toUpperCase)
        String UString = name.toUpperCase();
        System.out.println(UString);

        // 4. String Method (name.trim)
        String nonTrimmedString = "      Sandeep    ";
        System.out.println(nonTrimmedString);
        System.out.println(nonTrimmedString.trim());

        // 5. String Method (name.subString)
        System.out.println(name.substring(2));

        // 6. String Method (name.substring(int start,int end)

        // 7. String Method (name.starWith)
        System.out.println(name.startsWith("San"));

        // 8. String Method (name.endsWith)
        System.out.println(name.startsWith("San"));

        // 9. String Method (name.CharAt(2))
        System.out.println(name.charAt(1));

        // 10. String Method (name.indexOf(s))
        System.out.println(name.indexOf("p"));

        // 11. String Method (modifiedName.index)
        String modifiedName = "Sandeepeep";
        System.out.println(modifiedName.indexOf("eep"));
        




    }
}
