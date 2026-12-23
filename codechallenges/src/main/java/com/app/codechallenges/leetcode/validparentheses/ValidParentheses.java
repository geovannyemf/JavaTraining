package com.app.codechallenges.leetcode.validparentheses;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public class ValidParentheses {

    public static boolean isValid(String s) {
        Map<Character, Character> map = new HashMap<>();
        map.put('}', '{');
        map.put(']', '[');
        map.put(')', '(');
        ArrayDeque<Character> arrDeque = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            
            if(!arrDeque.isEmpty() && arrDeque.peekLast() == map.get(c)) {
                // System.out.println("Pop = "+arrDeque.pollLast());
                arrDeque.pollLast();
            } else {
                arrDeque.add(c);
            }
            
            // System.out.println("Insert = "+c);
            
        }
        return arrDeque.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("Is valid "+ isValid("{[()]}"));        
        System.out.println("Is valid "+ isValid("([)]"));        
        System.out.println("Is valid "+ isValid("({}[{()}])"));      
        System.out.println("Is valid "+ isValid("(]"));  
    }
}
