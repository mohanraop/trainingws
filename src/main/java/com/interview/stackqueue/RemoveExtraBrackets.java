package com.interview.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Date 03/17/2015
 * @author tusrao
 * 
 * Given a string with unbalanced brackets how do you remove minimum number
 * of extra brackets so that you are left with balanced brackets in the string
 * 
 * e.g )( -> empty string
 *     (a) -> (a)
 *     ((mnq)abc))) -> ((mna)abc)
 *     (abc)(( -> (abc)
 * 
 * Solution 1
 * Keep a stack. When non bracket character shows up just skip it.
 * When an opening bracket shows up just add it.
 * When closing bracket shows up, see if top of stack is opening bracket. If yes
 * then just remove that from stack else add closing bracket into the stack.
 * 
 * Solution 2
 * This can be done without stack as well. Keep count of open and close brackets.
 * Any time closeBracket gets more than openBracket do not put it in result.
 * After we are done iterating input again if openBracket is more than closeBracket
 * get rid of last (openBracket-closeBracket) open brackets.
 * 
 * Test cases:
 * empty string
 * String with )(
 * String with all opening brackets
 * String with all closing brackets
 * String with mix of open close brackets and characters between them
 * String with already balanced parenthesis
 *
 */
public class RemoveExtraBrackets {

    public int remove(char input[]){
        if(input == null){
            return 0;
        }
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i=0; i < input.length; i++){
            //skip non bracket characters
            if(input[i] != '(' && input[i] != ')'){
                continue;
            }
            
            //add opening brackets
            if(input[i] == '('){
                dq.addFirst(i);
            }
            else if(input[i] == ')'){
                //if top is opening bracket just remove from stack else add closing bracket
                if(!dq.isEmpty() && input[dq.peekFirst()] == '('){
                    dq.pollFirst();
                }else{
                    dq.addFirst(i);
                }
            }
        }
        int index = 0;
        //iterate through list again and don't add leftover
        //characters from stack in final result
        for(int i=0; i < input.length; i++){
            if(!dq.isEmpty() && i == dq.peekLast()) {
                dq.pollLast();
            }else {
                input[index++] = input[i];
            }
        }
        return index;
    }
    
    /**
     * This method does not uses stack and does inplace conversion
     */
    public int removeWithoutExtraSpace(char input[]){
        int openBrackets = 0;
        int closeBrackets = 0;
        
        int index = 0;
        for(int i=0; i < input.length; i++){
            if(input[i] != '(' && input[i] != ')'){
                input[index++] = input[i]; 
                continue;
            }
            if(input[i] == '('){
                openBrackets++;
                input[index++] = input[i];
            }else {
                //add close bracket to input only if it is 
                //less than open bracket count.
                if(closeBrackets < openBrackets){
                    input[index++] = input[i];
                    closeBrackets++;
                }
            }
        }
        
        //iterate through result get rid of extra open brackets if any towards
        //the end
        if(openBrackets > closeBrackets){
            int newIndex = 0;
            int seenOpenBracket = 0;
            for(int i=0; i < index; i++){
                if(input[i] == '('){
                    seenOpenBracket++;
                }
                if(input[i] != '(' || seenOpenBracket <= closeBrackets){
                    input[newIndex++] = input[i];
                }
            }
            index = newIndex;
        }
        return index;
    }
    
    public static void printArray(char input[], int size) {
        for(int i=0; i < size; i++){
            System.out.print(input[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args){
        RemoveExtraBrackets reb = new RemoveExtraBrackets();
        String[] tests = {")(", "(((abc)(lm)(()", "(((c)(l))))(()))", "((((", "))))", "((Test))(Great)"};
        for(String test : tests){
            char[] input = test.toCharArray();
            printArray(input, reb.remove(input));
            char[] input2 = test.toCharArray();
            printArray(input2, reb.removeWithoutExtraSpace(input2));
        }
    }
}
