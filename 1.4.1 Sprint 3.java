else if (input.equals("help") || input.equals("?"))
{
    System.out.println("Moves are right, left, up, down");
    System.out.println("Jumps are jump, jumpleft, jumpup, jumpdown");
    System.out.println("Other commands are pickup, trap, replay, help, quit");
}
else if (input.equals("replay"))
{
    System.out.println("score " + score);
    System.out.println("steps " + game.getSteps());
    score += game.replay();
}
else if (input.equals("quit") || input.equals("q"))
{
    play = false;
}
else
{
    System.out.println("Invalid command");
    score = score - 1;
}