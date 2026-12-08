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