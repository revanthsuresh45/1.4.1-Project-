else if (input.equals("pickup") || input.equals("p"))
{
    score += game.pickupPrize();
}
else if (input.equals("trap") || input.equals("t"))
{
    if (game.isTrap(0, 0))
    {
        score += game.springTrap(0, 0);
    }
    else
    {
        System.out.println("There is no trap here");
        score = score - 5;
    }
}