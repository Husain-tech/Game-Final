package dk.sdu.cbse.score;

import dk.sdu.CommonScore.ScoreService;

public class ScoreKeeper implements ScoreService {

    private static int points = 0;

    @Override
    public void add(int amount) {
        points += amount;
    }

    @Override
    public int getScore() {
        return points;
    }

    @Override
    public void reset() {
        points = 0;
    }
}
