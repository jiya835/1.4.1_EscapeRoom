/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;
/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
//debug replay, check score works

      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */
  public static void main(String[] args)

 {     
   // welcome message

   System.out.println("Welcome to EscapeRoom!");
   System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
   System.out.println("pick up all the prizes.\n");

   GameGUI game = new GameGUI();
   game.createBoard();

   // size of move
   int m = 60;
   // individual player moves
   int px = 0;
   int py = 0;
   int score = 0;
   boolean trapChecked = false;

   Scanner in = new Scanner(System.in);
   String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
   "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
   "pickup", "p", "quit", "q", "replay", "help", "?", "checktrap", "springtrap"};

    // set up game
   boolean play = true;
   while (play){
       /* TODO: get all the commands working */
   /* Your code here */
       while (play){

           System.out.println("Enter a command (type help for commands):");

           String command = UserInput.getLine();

           int points = 0;
           // help menu, does not change score
           if (command.equals("help") || command.equals("?")) {
               System.out.println("commands:");
               System.out.println("r or right is to move right");
               System.out.println("l or left is to move left");
               System.out.println("u or up is to move up");
               System.out.println("d or down is to move down");
               System.out.println("jr or jump is to jump right");
               System.out.println("jl or jumpleft is to jump left");
               System.out.println("ju or jumpup is to jump up");
               System.out.println("jd or jumpdown is to jump down");
               System.out.println("p or pickup is to pick up a prize");
               System.out.println("checktrap is to check for a trap");
               System.out.println("springtrap is to spring a trap (check first)");
               System.out.println("q or quit is to end game");
               System.out.println("replay is to replay game");
               System.out.println("help or ? is to show commands");
           }

           // basic movements, 1 point if nothing is in the way
           else if (command.equals("r") || command.equals("right")) {
               points = game.movePlayer(m, 0);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }
           else if (command.equals("l") || command.equals("left")) {
               points = game.movePlayer(-m, 0);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }
           else if (command.equals("u") || command.equals("up")) {
               points = game.movePlayer(0, -m);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }
           else if (command.equals("d") || command.equals("down")) {
               points = game.movePlayer(0, m);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }

           // jump movements
           else if (command.equals("jump") || command.equals("jr")) {
               points = game.movePlayer(2*m, 0);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;

           }
           else if (command.equals("jumpleft") || command.equals("jl")) {
               points = game.movePlayer(-2*m, 0);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }
           else if (command.equals("jumpup") || command.equals("ju")) {
               points = game.movePlayer(0, -2*m);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }
           else if (command.equals("jumpdown") || command.equals("jd")) {
               points = game.movePlayer(0, 2*m);
               score += points;
               if (points == 0) {
                   score++;
               }
               trapChecked = false;
           }

           // check for a trap, 0, 0 means the space the player is on
           else if (command.equals("checktrap")) {
               trapChecked = true;
               if (game.isTrap(0, 0)) {

                   System.out.println("There is a trap here.");
               }
               else {
                   System.out.println("There is no trap here.");

               }
           }
           // spring a trap, must check first
           else if (command.equals("springtrap")) {
               if (!trapChecked) {
                   System.out.println("Check for a trap first.");
               }
               else {
                   score += game.springTrap(0, 0);
                   trapChecked = false;
               }
           }

           // prizes
           else if (command.equals("pickup") || command.equals("p")) {
               score += game.pickupPrize();
           }

           // quit ends the loop
           else if (command.equals("q") || command.equals("quit")) {
               play = false;
           }

           // replay shows score and steps, then resets
           else if (command.equals("replay")) {
               System.out.println("steps=" + game.getSteps());
               score += game.replay();
               System.out.println("score=" + score);
               score = 0;
               trapChecked = false;
           }

           // invalid command
           else {
               System.out.println("Invalid command! Penalty: -1 point.");
               score--;
           }

           System.out.println("Current score: " + score);
       }
   }
   score += game.endGame();

   System.out.println("score=" + score);
   System.out.println("steps=" + game.getSteps());
 }
}
