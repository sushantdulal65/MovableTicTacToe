// Author: Sushant

import java.util.Scanner;

class BasicTicTacToe {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Tic Tac Toe ===");

        // choice contains of numbers from 1 to 9 from user to denote the position of a tic tac toe to user. Default value is 0  to signify
        // that the choice hasn't been made initially. 
        int choice = 0;

        // turn is used to signify turn. Initially initialized to 0. Player 1 is turn 1, and player 2 is turn 2. Also used for the display.
        int turn = 0;

        // Board representation: 0 = empty, 1 = Player 1, 2 = Player 2 
         int[] arr = {0, 0, 0, 0, 0, 0, 0, 0, 0};

        //  Alll Winning combinations for a tic-tac-toe game
        int[][] winCom = {{0, 1, 2}, {0, 3, 6}, {0, 4, 8}, {1, 4, 7}, {2, 5, 8}, {2, 4, 6}, {3, 4, 5},
        {6, 7, 8}};
       

        while (true) {

            // to count the number of 0's to see if it is draw if count is 9
             int draw_check_counter = 0; 


            // Display loop: displays the array in tic-tac-toe format
            for (int i = 1; i <= 9; i++) {
                if (choice == i) {
                    arr[i - 1] = turn;  // rewrites a particular array position if player selects a valid position in the array
                }
                System.out.print("|" + arr[i - 1]);
                if (i % 3 == 0) {       // break line at multiples of 3
                    System.out.println("|");
                }
            }

            // Win Check loop: Checks if during the current run if any player has won the game by comparing with the winCom(winnning combination) array
            for (int i = 0; i < 8; i++) {
                if ((arr[winCom[i][0]] != 0) && (arr[winCom[i][0]] == arr[winCom[i][1]])
                        && (arr[winCom[i][0]] == arr[winCom[i][2]])) {
                    System.out.println("\nPlayer " + turn + " wins.");
                    System.exit(0);
                }
            }

            // Draw Check Block : Checks if the game is draw by looking if all the array elements are non-empty--
            for(int i=0;i<9;i++) 
                if(arr[i]!=0)
                    draw_check_counter=draw_check_counter+1;

            if(draw_check_counter>=9)
                {
                    System.out.println("Draw");
                    System.exit(0);
                }
            //---------------------------------------------------------------------------------------------------
            
            //Changes turn in every iteration to 1 or 2
            turn = turn % 2 + 1;
            
            // Display for the user
            if (turn == 1) 
                System.out.println("Player 1 Turn"); 
            else 
                System.out.println("Player 2 Turn");
            
            // input time
            choice = scanner.nextInt();

            // input validation

           
            while (choice<1 || choice>9 || arr[choice-1]!=0)
            {
                if(choice<1 || choice>9)
                    System.out.println("----Wrong Position----\nPlease retry a valid position");
                else
                    System.out.println("Square already covered.\nChoose different position");
                choice = scanner.nextInt();

            }
        }
    }
}
