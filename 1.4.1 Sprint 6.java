import java.util.Scanner;

public class EscapeRoom
{
  public static void main(String[] args) 
  {      
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    int m = 60; 
    int px = 0;
    int py = 0; 
    
    int score = 0;

    Scanner in = new Scanner(System.in);

    String[] validCommands = { 
      "right", "left", "up", "down", "r", "l", "u", "d",
      "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
      "pickup", "p", "quit", "q", "replay", "help", "?"
    };
  
    boolean play = true;

    while (play)
    {
      System.out.print("Enter command:");

      // Sprint 6: allows invalid commands to be handled by our program
      String input = UserInput.getLine().toLowerCase();

      if (input.equals("right") || input.equals("r"))
      {
        px = m;
        py = 0;
        score += game.movePlayer(px, py);
        score++;
      }

      else if (input.equals("left") || input.equals("l"))
      {
        px = -m;
        py = 0;
        score += game.movePlayer(px, py);
        score++;
      }

      else if (input.equals("up") || input.equals("u"))
      {
        px = 0;
        py = -m;
        score += game.movePlayer(px, py);
        score++;
      }

      else if (input.equals("down") || input.equals("d"))
      {
        px = 0;
        py = m;
        score += game.movePlayer(px, py);
        score++;
      }

      else if (input.equals("jump") || input.equals("jr"))
      {
        px = 2 * m;
        py = 0;
        score += game.movePlayer(px, py);
      }

      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        px = -2 * m;
        py = 0;
        score += game.movePlayer(px, py);
      }

      else if (input.equals("jumpup") || input.equals("ju"))
      {
        px = 0;
        py = -2 * m;
        score += game.movePlayer(px, py);
      }

      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        px = 0;
        py = 2 * m;
        score += game.movePlayer(px, py);
      }

      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }

      else if (input.equals("replay"))
      {
        System.out.println("score=" + score);
        System.out.println("steps=" + game.getSteps());

        score += game.replay();
        score = 0;
      }

      else if (input.equals("quit") || input.equals("q"))
      {
        play = false;
      }

      // Sprint 6: help command
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Valid commands:");
        System.out.println("right, left, up, down");
        System.out.println("r, l, u, d");
        System.out.println("jump, jr, jumpleft, jl");
        System.out.println("jumpup, ju, jumpdown, jd");
        System.out.println("pickup, p");
        System.out.println("replay");
        System.out.println("quit, q");
        System.out.println("help, ?");
      }

      // Sprint 6: invalid command penalty
      else
      {
        System.out.println("Invalid command.");
        score--;
      }

      // Trap check
      if (play && game.isTrap(0, 0))
      {
        score += game.springTrap(0, 0);
      }
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}