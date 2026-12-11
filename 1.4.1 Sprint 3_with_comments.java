else if (input.equals("help") || input.equals("?"))
{
    // show all the commands, score stays the same
    System.out.println("Moves are right, left, up, down");
    System.out.println("Jumps are jump, jumpleft, jumpup, jumpdown");
    System.out.println("Other commands are pickup, trap, replay, help, quit");
}
else if (input.equals("replay"))
{
    // show score and steps first, then reset the game
    System.out.println("score " + score);
    System.out.println("steps " + game.getSteps());
    score += game.replay();
}
else if (input.equals("quit") || input.equals("q"))
{
    // stop the game loop
    play = false;
}
else
{
    // command not recognized, lose 1 point
    System.out.println("Invalid command");
    score = score - 1;
}