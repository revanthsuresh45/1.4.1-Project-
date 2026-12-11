else if (input.equals("pickup") || input.equals("p"))
{
    // pick up the prize, add points to the score
    score += game.pickupPrize();
}
else if (input.equals("trap") || input.equals("t"))
{
    // check if there is a trap, if yes then spring it
    if (game.isTrap(0, 0))
    {
        score += game.springTrap(0, 0);
    }
    else
    {
        // no trap here, lose 5 points
        System.out.println("There is no trap here");
        score = score - 5;
    }
}