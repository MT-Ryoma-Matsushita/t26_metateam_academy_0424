package jp.co.metateam.training;

import javax.sound.midi.SysexMessage;

public class Training {
    public static void main(String[] args) {
        // 問1
        int N = 30;
        int A = 10;
        int C = N - A;
        System.out.println(C);

        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        int r = n - m * p;
        System.out.println(r);

        // 問3
        String []  mesage ={"book", "pen", "car", "computer"};
        int max = mesage[0].length();
        int min = mesage[0].length();
        int variation = 0; //出力したいもの
        for(int i = 1; i < mesage.length; i++){
            int tmp = mesage[i].length(); //とりあえず格納
            if(tmp > max) max = tmp;
            if(tmp < min) min = tmp; 
        }
        variation = max - min;
        System.out.println(variation);
    }
}
