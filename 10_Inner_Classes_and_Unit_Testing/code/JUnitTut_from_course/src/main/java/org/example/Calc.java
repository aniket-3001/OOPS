package org.example;

public class Calc{
    public int square(int num){
        return num*num;
    }
    public int count(String A){
        int count =0;
        int length = A.length();
        for(int i=0; i<length ; i++){
            if (A.charAt(i)=='A' || A.charAt(i)=='a'){
                count+=1;
            }
        }
        return count;
    }
}