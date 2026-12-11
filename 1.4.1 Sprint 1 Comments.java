// Player wants to move right
if (input.equals("right") || input.equals("r"))
{
    // Move the player right by m spaces
    // result will be 0 if the move worked
    int result = game.movePlayer(m, 0);
    score += result;
    // Give 1 point for a successful move
    if (result == 0)
        score++;
}
// Player wants to move left
else if (input.equals("left") || input.equals("l"))
{
    // Move the player left by m spaces
    int result = game.movePlayer(-m, 0);
    score += result;
    if (result == 0)
        score++;
}
// Player wants to move up
else if (input.equals("up") || input.equals("u"))
{
    // Move the player up by m spaces
    int result = game.movePlayer(0, -m);
    score += result;
    if (result == 0)
        score++;
}
// Player wants to move down
else if (input.equals("down") || input.equals("d"))
{
    // Move the player down by m spaces
    int result = game.movePlayer(0, m);
    score += result;
    if (result == 0)
        score++;
}