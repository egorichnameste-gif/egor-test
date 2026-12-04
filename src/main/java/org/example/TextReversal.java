package org.example;

public class TextReversal {
    public static String reverse(String a){
        int left = 0;
        int right =a.length()-1;
        char[] chars = a.toCharArray();
        while (left < right) {
            if (!Character.isLetter(chars[left])) {
                left++;
            } else if (!Character.isLetter(chars[right])) {
                right--;
            } else {
                char tmp = chars[left];
                chars[left] = chars[right];
                chars[right] = tmp;
                left++;
                right--;}}
        return new String(chars);
    }
    }

