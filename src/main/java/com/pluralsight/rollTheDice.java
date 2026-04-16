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

        for (int i = 1; i < 101; i+=1){

            roll1 = dice.roll();
            roll2 = dice.roll();
            int sum = roll1 + roll2;
            System.out.printf("roll %d: %d - %d Sum: %d\n",i,roll1,roll2,sum);


            if (sum == 2){
                amountRoll2 += 1;
            }else if (sum == 4){
                amountRoll4 += 1;
            }else if (sum == 6){
                amountRoll6 += 1;
            }else if (sum == 7){
                amountRoll7 +=1;
            }

        }
        System.out.println("amount of 2 rolled: " + amountRoll2);
        System.out.println("amount of 4 rolled: " + amountRoll4);
        System.out.println("amount of 6 rolled: " + amountRoll6);
        System.out.println("amount of 7 rolled: " + amountRoll7);






    }

}
