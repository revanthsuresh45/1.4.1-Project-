import java.util.Scanner;

public class EscapeRoom
{
    public static void main(String[] args)
    {
        // starts the game
        System.out.println("Welcome to EscapeRoom!");
        System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
        System.out.println("pick up all the prizes.\n");

        // creates the game board
        GameGUI game = new GameGUI();
        game.createBoard();

        // movement variables
        int m = 60;
        int px = 0;
        int py = 0;

        // keeps track of the score
        int score = 0;

        // creates scanner
        Scanner in = new Scanner(System.in);

        // stores all commands
        String[] validCommands = {
            "right", "left", "up", "down",
            "r", "l", "u", "d",
            "jump", "jr", "jumpleft", "jl",
            "jumpup", "ju", "jumpdown", "jd",
            "pickup", "p",
            "quit", "q",
            "replay",
            "help", "?"
        };

        // keeps the game running
        boolean play = true;

        while (play)
        {
            System.out.print("Enter command:");

            // sprint 6 gets the player command
            String input = UserInput.getLine().toLowerCase();

            // sprint 1 moves right
            if (input.equals("right") || input.equals("r"))
            {
                px = m;
                py = 0;
                score += game.movePlayer(px, py);
                score++;
            }

            // sprint 1 moves left
            else if (input.equals("left") || input.equals("l"))
            {
                px = -m;
                py = 0;
                score += game.movePlayer(px, py);
                score++;
            }

            // sprint 1 moves up
            else if (input.equals("up") || input.equals("u"))
            {
                px = 0;
                py = -m;
                score += game.movePlayer(px, py);
                score++;
            }

            // sprint 1 moves down
            else if (input.equals("down") || input.equals("d"))
            {
                px = 0;
                py = m;
                score += game.movePlayer(px, py);
                score++;
            }

            // sprint 2 jumps right
            else if (input.equals("jump") || input.equals("jr"))
            {
                px = 2 * m;
                py = 0;
                score += game.movePlayer(px, py);
            }

            // sprint 2 jumps left
            else if (input.equals("jumpleft") || input.equals("jl"))
            {
                px = -2 * m;
                py = 0;
                score += game.movePlayer(px, py);
            }

            // sprint 2 jumps up
            else if (input.equals("jumpup") || input.equals("ju"))
            {
                px = 0;
                py = -2 * m;
                score += game.movePlayer(px, py);
            }

            // sprint 2 jumps down
            else if (input.equals("jumpdown") || input.equals("jd"))
            {
                px = 0;
                py = 2 * m;
                score += game.movePlayer(px, py);
            }

            // sprint 3 picks up a prize
            else if (input.equals("pickup") || input.equals("p"))
            {
                score += game.pickupPrize();
            }

            // sprint 5 replays the game
            else if (input.equals("replay"))
            {
                // shows the score before replaying
                System.out.println("score=" + score);

                // shows the number of steps
                System.out.println("steps=" + game.getSteps());

                // resets the game
                score += game.replay();

                // resets the score
                score = 0;
            }

            // sprint 5 quits the game
            else if (input.equals("quit") || input.equals("q"))
            {
                play = false;
            }

            // sprint 6 shows all commands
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

            // sprint 6 handles invalid commands
            else
            {
                System.out.println("Invalid command.");

                // removes one point
                score--;
            }

            // sprint 4 checks for traps
            if (play && game.isTrap(0, 0))
            {
                // updates score if a trap is activated
                score += game.springTrap(0, 0);
            }
        }

        // ends the game
        score += game.endGame();

        // prints final score
        System.out.println("score=" + score);

        // prints final steps
        System.out.println("steps=" + game.getSteps());
    }
}