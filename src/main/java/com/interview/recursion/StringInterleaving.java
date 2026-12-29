package com.interview.recursion;

/**
 * Prints every interleaving of two strings, i.e. every merge which keeps the relative order of the
 * characters of each string.
 * Time complexity O(C(m + n, m) * (m + n)), space complexity O(m + n).
 */
public class StringInterleaving {

    public void interleaving(char[] str1, char[] str2, int len1, int len2, int current, char[] result){
        if(current == result.length){
            System.out.println(new String(result));
            return;
        }

        if(len1 < str1.length){
            result[current] = str1[len1];
            interleaving(str1, str2, len1+1, len2, current+1, result);
        }
        if(len2 < str2.length){
            result[current] = str2[len2];
            interleaving(str1,str2,len1,len2+1,current+1,result);
        }
    }
    
    public static void main(String[] args){
        
        StringInterleaving si = new StringInterleaving();
        String str1 ="AB";
        String str2 = "CDE";
        char[] result = new char[str1.length() + str2.length()];
        si.interleaving(str1.toCharArray(), str2.toCharArray(), 0, 0, 0, result);
    }
    
}
