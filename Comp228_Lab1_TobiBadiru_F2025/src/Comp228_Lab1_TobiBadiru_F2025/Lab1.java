package Comp228_Lab1_TobiBadiru_F2025;

import java.security.SecureRandom;

public class Lab1
{
    public static void main(String[] args)
    {
        SecureRandom randomNumbers = new SecureRandom();

        int numberOfDice = 4; // always use 4 dice
        int total = 0;
        int goal = 0;
        boolean gameOver = false;

        // first roll
        System.out.print("Hey Geek! You rolled: ");

        for (int i = 0; i < numberOfDice; i++)
        {
            int face = 1 + randomNumbers.nextInt(6);
            total = total + face;
            System.out.print(face + " ");
        }

        System.out.println();
        System.out.println("Total: " + total);

        // rules of first roll
        if (total == 13)
        {
            System.out.println("You rolled 13. You LOSE!");
            gameOver = true;
        }
        else if (total == 7 || total == 11 || total == 15 || total == 21)
        {
            System.out.println("You WIN!");
            gameOver = true;
        }
        else if (total == 10 || total == 12 || total == 19 ||
                 total == 20 || total == 22 || total == 23 || total == 24)
        {
            System.out.println("You LOSE!");
            gameOver = true;
        }
        else
        {
            goal = total;
            System.out.println("Your GOAL is now " + goal);
            System.out.println("Rolling again...");
        }

        // next roll
        while (!gameOver)
        {
            total = 0;

            System.out.print("Hey Geek! You rolled: ");

            for (int i = 0; i < numberOfDice; i++)
            {
                int face = 1 + randomNumbers.nextInt(6);
                total = total + face;
                System.out.print(face + " ");
            }

            System.out.println();
            System.out.println("Total: " + total);

            if (total == 13)
            {
                System.out.println("You rolled 13. You LOSE!");
                gameOver = true;
            }
            else if (total == goal)
            {
                System.out.println("You hit your GOAL. You WIN!");
                gameOver = true;
            }
            else
            {
                System.out.println("Rolling again...");
            }
        }
    }
}
