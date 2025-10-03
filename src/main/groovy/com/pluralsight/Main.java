package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        Dice myDice = new Dice();




        //counters

        int counter2 = 0;
        int counter4 = 0;
        int counter6 = 0;
        int counter7 = 0;

        for (int i = 1; i < 101; i++) {
            int roll1 = myDice.RollDice();
            int roll2 = myDice.RollDice();
            int sum = roll1 + roll2;
            System.out.println("Roll" + i + ": " + roll1 + " - " + roll2 + " sum: " + sum);




        }




    }
}
