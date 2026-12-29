package com.interview.recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Prints every interpretation of an array of digits as letters (1 = a ... 26 = z). A table t[i][l-1] holds the
 * letter formed by the l digits starting at i ('0' when invalid), then a recursion consumes 1 or 2 digits at a time.
 * Time complexity O(2^n), space complexity O(n).
 *
 * http://www.geeksforgeeks.org/find-all-possible-interpretations/
 */
public class InterpretationOfArray {

    public void interpret(int[] arr){
        char[][] t = new char[arr.length][2];
        for(int i=0; i < arr.length; i++){
            t[i][0] = getRepresentation(arr[i]);
            // a two digit number must not start with 0 ("05" is not 'e')
            t[i][1] = i + 1 < arr.length && arr[i] != 0 ? getRepresentation(arr[i]*10 + arr[i+1]) : '0';
        }
        List<Character> result = new ArrayList<>();
        interpret(arr.length,0,result,t);
    }
    
    private void interpret(int len,int pos,List<Character> result,char[][] t){
        if(pos== len){
            print(result);
            return;
        }
        if(t[pos][0] != '0'){
            result.add(t[pos][0]);
            interpret(len,pos+1,result,t);
            result.removeLast();
        }

        if(pos+1 < len && t[pos][1] != '0'){
            result.add(t[pos][1]);
            interpret(len, pos+2, result, t);
            result.removeLast();
        }

    }
    
    private void print(List<Character> result){
        result.forEach(ch -> System.out.print(ch + " "));
        System.out.println();
    }
    
    private char getRepresentation(int number){
        if(number > 26 || number <= 0){
            return '0';
        }
        return (char)('a' + number -1);
    }
    
    public static void main(String[] args){
        int[] arr = {1,2,6,1,7};
        InterpretationOfArray ioa = new InterpretationOfArray();
        ioa.interpret(arr);
    }
    
}
