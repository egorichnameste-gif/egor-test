package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String a =" J@va the be$t!123";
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
String result = new String(chars);
        System.out.println(result);//

}}