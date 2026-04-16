package com.pluralsight;

public class rollTheDice {
    public static void main(String[] args) {

        Dice dice = new Dice();
        //variables
        int roll1 = dice.roll();
        int roll2 = dice.roll();
        //Variable counter for 2,4,6,7
        int amountRoll2 = 0;
        int amountRoll4 = 0;
        int amountRoll6 = 0;
        int amountRoll7 = 0;

        for (int i = 0; i < 100; i+=1){

            roll1 = dice.roll();
            roll2 = dice.roll();
            int sum = roll1 + roll2;

            System.out.println(sum);

        }






    }

}
